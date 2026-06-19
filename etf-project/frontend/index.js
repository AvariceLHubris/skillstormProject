const BACKEND_URL = new URL("http://localhost:8080/etfs")
const allETFs = [];
let selectedETF;
let currentPage = 0;
let currentAssetClass = "";

// Message popup on success & failure.
function showMessage(message, type = "success") {
    const container = document.getElementById("message-container");
    const messageElement = document.createElement("div");

    if (type == "error") {
        messageElement.style.backgroundColor = "var(--color-red-950)"
    } else {
        messageElement.style.backgroundColor = "var(--color-shadow-grey-800)"
    }

    messageElement.innerText = message;
    container.appendChild(messageElement);

    // Animate it.
    requestAnimationFrame(() => { messageElement.style.opacity = "1"; });
    setTimeout(() => {
        messageElement.style.opacity = "0";
        setTimeout(() => messageElement.remove(), 300);
    }, 4000);
}

// Formatting functions
const addStylingClassToElement = (element, stylingClass) => {
    element.classList.add(stylingClass);
}


function nFormatter(num, digits) {
    const lookup = [
        { value: 1, symbol: "" },
        { value: 1e3, symbol: "K" },
        { value: 1e6, symbol: "Mil." },
        { value: 1e9, symbol: "Bil." },
        { value: 1e12, symbol: "Tril." },
    ];
    const regexp = /\.0+$|(?<=\.[0-9]*[1-9])0+$/;
    const item = lookup.findLast(item => num >= item.value);
    return "$".concat(item ? (num / item.value).toFixed(digits).replace(regexp, "").concat(" ").concat(item.symbol) : "0");
}

const createETFRow = (etf) => {
    let tr = document.createElement("tr");
    let nameTD = document.createElement("td");
    let tickerTD = document.createElement("td");
    let expense_ratioTD = document.createElement("td");
    expense_ratioTD.classList.add("low-priority-column");
    let asset_classTD = document.createElement("td");
    asset_classTD.classList.add("low-priority-column");
    let net_asset_valueTD = document.createElement("td");
    net_asset_valueTD.classList.add("low-priority-column");
    let assets_under_managementTD = document.createElement("td");
    assets_under_managementTD.classList.add("low-priority-column");
    let number_of_holdingsTD = document.createElement("td");
    number_of_holdingsTD.classList.add("low-priority-column");
    let inception_dateTD = document.createElement("td");
    inception_dateTD.classList.add("low-priority-column");

    let buttonGroupTD = document.createElement("div")
    let editBtnTD = document.createElement("td");
    let delBtnTD = document.createElement("td");

    nameTD.innerText = etf.name;
    nameTD.title = nameTD.innerText;
    tickerTD.innerText = etf.ticker;
    expense_ratioTD.innerText = new Intl.NumberFormat("us-EN", { style: "percent", minimumFractionDigits: 2 }).format(etf.expenseRatio);
    expense_ratioTD.title = expense_ratioTD.innerText;
    asset_classTD.innerText = etf.assetClass;
    asset_classTD.title = asset_classTD.innerText;
    net_asset_valueTD.innerText = new Intl.NumberFormat("us-EN", { style: "currency", currency: "USD" }).format(
        etf.netAssetValue,
    );
    net_asset_valueTD.title = net_asset_valueTD.innerText;
    assets_under_managementTD.innerText = nFormatter(etf.assetsUnderManagement, 4);
    assets_under_managementTD.title = assets_under_managementTD.innerText;
    number_of_holdingsTD.innerText = etf.numberOfHoldings;
    number_of_holdingsTD.title = number_of_holdingsTD.innerText;
    inception_dateTD.innerText = etf.inceptionDate;
    inception_dateTD.title = inception_dateTD.innerText;

    editBtnTD.innerHTML = `<button class="rounded-md bg-yellow-500 ml-2 px-1.5 py-1.5 text-sm font-semibold text-white shadow-xs hover:bg-yellow-700 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-indigo-500 cursor-pointer" id="EDIT-${etf.id}" onclick="activateUpdateETF(${etf.id})">Edit</button>`;
    delBtnTD.innerHTML = `<button class="rounded-md bg-red-800 mr-1 px-1.5 py-1.5 text-sm font-semibold text-white shadow-xs hover:bg-red-950 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-indigo-500 cursor-pointer" id="DEL-${etf.id}" onclick="activateDeleteETF(${etf.id})">Delete</button>`;
    buttonGroupTD.classList.add("flex")
    buttonGroupTD.classList.add("justify-between")
    buttonGroupTD.classList.add("my-1")
    buttonGroupTD.appendChild(editBtnTD);
    buttonGroupTD.appendChild(delBtnTD);


    tr.appendChild(nameTD);
    tr.appendChild(tickerTD);
    tr.appendChild(expense_ratioTD);
    tr.appendChild(asset_classTD);
    tr.appendChild(net_asset_valueTD);
    tr.appendChild(assets_under_managementTD);
    tr.appendChild(number_of_holdingsTD);
    tr.appendChild(inception_dateTD);
    tr.appendChild(buttonGroupTD);
    tr.setAttribute("id", `TR-${etf.id}`)

    return tr;
}

// Table functions
const addETFToTable = (etf, bottomOfTable = true) => {

    let tr = createETFRow(etf);
    let tableBody = document.getElementById("etf-table-body");

    if (bottomOfTable) {
        tableBody.appendChild(tr);
    }
    else {
        tableBody.insertBefore(tr, tableBody.firstChild);
    }

    allETFs.push(etf);
}

const removeETFFromTable = (etfID) => {
    document.getElementById(`TR-${etfID}`).remove();
}

const editETFInTable = (updatedEtf) => {
    let oldETFRow = document.getElementById(`TR-${updatedEtf.id}`);

    oldETFRow.replaceWith(
        createETFRow(updatedEtf)
    );

    for (let i = 0; i < allETFs.length; i++) {
        if (allETFs[i].id == updatedEtf.id) {
            allETFs[i] = updatedEtf;
            break;
        }
    }
}


// Interaction functions for table
function fetchAndAddETFs() {
    const url = new URL(BACKEND_URL);
    url.searchParams.set("page", currentPage);
    url.searchParams.set("size", 20);
    if (currentAssetClass) {
        url.searchParams.set("assetClass", currentAssetClass);
    }

    fetch(url)
        .then(response => {
            if (!response.ok) throw new Error("Failed");
            return response.json();
        })
        .then(page => {
            clearETFsTable();
            page.content.forEach(etf => addETFToTable(etf));

            document.getElementById("page-current").innerText = page.number + 1;
            document.getElementById("page-total").innerText = page.totalPages;
            document.getElementById("page-prev").disabled = page.first;
            document.getElementById("page-next").disabled = page.last;
        })
        .catch((error) => showMessage(`Failed to load ETFs:${error}`, "error"));
}

// Search bar event listener
document.getElementById("etf-search-bar").addEventListener("input", (input) => {
    let searchURL = new URL(BACKEND_URL);
    let searchMode = document.getElementById("search-mode").value;

    if (input.target.value == "") {
        clearETFsTable();
        fetchAndAddETFs();
        return;
    }

    switch (searchMode) {
        case "name-fuzzy":
            searchURL.search = new URLSearchParams({
                "name": input.target.value
            });
            break;

        case "ticker-start":
            searchURL.search = new URLSearchParams({
                "tickerStartsWith": input.target.value.toUpperCase()
            });
            break;
        case "ticker":
            searchURL.search = new URLSearchParams({
                "ticker": input.target.value.toUpperCase()
            })
    }

    fetch(searchURL).
        then(response => {

            if (response.status === 200) {
                return response.json();
            }
        }
        )
        .then(data => {
            if (!data) {
                return;
            }

            // Clear previous content.
            clearETFsTable()

            if (Array.isArray(data.content)) {
                data.content.forEach(etf => addETFToTable(etf));
            }
            else {
                addETFToTable(data);
            }
        })
        .catch(error => {
            showMessage(`Search failed: ${error}`, "error");
        })

});

// Simple refreshes and re-rendering for pagination
document.getElementById("page-prev").addEventListener("click", () => {
    currentPage -= 1;
    fetchAndAddETFs();
});

document.getElementById("page-next").addEventListener("click", () => {
    currentPage += 1;
    fetchAndAddETFs();
});

// Asset class filter
document.getElementById("asset-class-filter").addEventListener("change", (eventInfo) => {
    currentAssetClass = eventInfo.target.value;
    currentPage = 0;
    fetchAndAddETFs();
});

// Addtion activation function
const activateAddETF = () => {
    let popup = document.getElementById("new-popup");
    popup.style.display = "block";
}

// Addition close event listener
document.getElementById("new-popup-close").addEventListener("click", (eventInfo) => {

    // prevents any default actions from occuring - tells the DOM that this event is explicitly handled
    eventInfo.preventDefault();

    selectedETF = null;
    resetForms();
});

// Addition submission event listener
document.getElementById("new-etf-form").addEventListener("submit",
    (eventinfo) => {
        eventinfo.preventDefault();

        let input = new FormData(document.getElementById("new-etf-form"));

        const newEtf = {
            id: null,
            name: input.get("new-etf-name"),
            ticker: input.get("new-etf-ticker"),
            expenseRatio: input.get("new-etf-expense-ratio") / 100,
            assetClass: input.get("new-etf-asset-class"),
            netAssetValue: input.get("new-etf-nav"),
            assetsUnderManagement: input.get("new-etf-aum"),
            numberOfHoldings: input.get("new-etf-holdings"),
            inceptionDate: input.get("new-etf-date")
        };

        fetch(BACKEND_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(newEtf)
        })
            .then((httpresponse) => {
                switch (httpresponse.status) {
                    case 201:
                        return httpresponse.json();

                    case 400:
                        throw new Error(httpresponse.json().errors);

                    case 409:
                        throw new Error("Duplicate ETF.");

                    default:
                        throw new Error(`Unexpected status: ${httpresponse.status}`);
                }
            })
            .then((httpresponse) => {
                const etfData = httpresponse;
                addETFToTable(etfData, false);
                showMessage(`"${etfData.name}" was added successfully.`);
            }).catch((error) => {
                showMessage(`Failed to create ETF.\n${error}`, "error");
            })
            .finally(() => {
                resetForms();
            }
            );


    });

// Update activation function
const activateUpdateETF = (etfID) => {
    let popup = document.getElementById("update-popup");
    popup.style.display = "block";


    // finding the move that was selected
    for (let etf of allETFs) {
        if (etf.id === etfID) {
            selectedETF = etf;
            break;
        }
    }

    document.getElementById("update-etf-name").value = selectedETF.name;
    document.getElementById("update-etf-ticker").value = selectedETF.ticker;
    document.getElementById("update-etf-expense-ratio").value = selectedETF.expenseRatio * 100;
    document.getElementById("update-etf-asset-class").value = selectedETF.assetClass;
    document.getElementById("update-etf-nav").value = selectedETF.netAssetValue;
    document.getElementById("update-etf-aum").value = selectedETF.assetsUnderManagement;
    document.getElementById("update-etf-holdings").value = selectedETF.numberOfHoldings;
    document.getElementById("update-etf-date").value = selectedETF.inceptionDate;
}


// Update submission event listener
document.getElementById("update-etf-form").addEventListener("submit",
    (eventinfo) => {
        eventinfo.preventDefault();

        let input = new FormData(document.getElementById("update-etf-form"));

        const updatedEtf = {
            id: selectedETF.id, // Note the ID is set from the existing data.
            name: input.get("update-etf-name"),
            ticker: input.get("update-etf-ticker").toUpperCase(),
            expenseRatio: input.get("update-etf-expense-ratio") / 100,
            assetClass: input.get("update-etf-asset-class"),
            netAssetValue: input.get("update-etf-nav"),
            assetsUnderManagement: input.get("update-etf-aum"),
            numberOfHoldings: input.get("update-etf-holdings"),
            inceptionDate: input.get("update-etf-date")
        };

        fetch(`${BACKEND_URL}/${selectedETF.id}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(updatedEtf)
        })
            .then((httpresponse) => {
                switch (httpresponse.status) {
                    case 204:
                        editETFInTable(updatedEtf);
                        showMessage(`"${updatedEtf.name}" was updated successfully.`);
                        break;

                    case 409:
                        throw new Error("Duplicate EFT.");

                    default:
                        throw new Error(`Unexpected status: ${httpresponse.status}`);
                }
            })
            .catch((error) => {
                showMessage(`Failed to create ETF.\n${error}`, "error");
            })
            .finally(() => {
                resetForms();
                selectedETF = null;
            }
            );


    });

// Update close event listener
document.getElementById("update-popup-close").addEventListener("click", (eventInfo) => {
    eventInfo.preventDefault();

    selectedETF = null;
    resetForms();
});

// Deletion actiation event function
const activateDeleteETF = (etfID) => {
    let popup = document.getElementById("delete-popup");
    popup.style.display = "block";

    for (let etf of allETFs) {
        if (etf.id === etfID) {
            selectedETF = etf;
            break;
        }
    }

    document.getElementById("delete-etf-name").value = selectedETF.name;
    document.getElementById("delete-etf-ticker").value = selectedETF.ticker;
    document.getElementById("delete-etf-expense-ratio").value = new Intl.NumberFormat("us-EN", { style: "percent", minimumFractionDigits: 2 }).format(
        selectedETF.expenseRatio);
    document.getElementById("delete-etf-asset-class").value = selectedETF.assetClass;
    document.getElementById("delete-etf-nav").value = new Intl.NumberFormat("us-EN", { style: "currency", currency: "USD" }).format(
        selectedETF.netAssetValue);
    document.getElementById("delete-etf-aum").value = nFormatter(selectedETF.assetsUnderManagement, 4);
    document.getElementById("delete-etf-holdings").value = selectedETF.numberOfHoldings;
    document.getElementById("delete-etf-date").value = selectedETF.inceptionDate;
}

// Deletion submission event listener
document.getElementById("delete-etf-form").addEventListener("submit", (eventInfo) => {
    eventInfo.preventDefault();

    fetch(BACKEND_URL + `/${selectedETF.id}`, { method: "DELETE" })
        .then((httpresponse) => {

            switch (httpresponse.status) {
                case 204:
                    showMessage(`"${selectedETF.name}" was deleted.`);
                    removeETFFromTable(selectedETF.id);
                    break;
                case 404:
                    throw new Error("ETF not found.");
                default:
                    throw new Error(`Unexpected status: ${httpresponse.status}`);
            }
        })
        .catch((error) => {
            showMessage(`Failed to delete ETF.\n${error}`, "error");
        })
        .finally(() => {
            resetForms();
            selectedETF = null;
        })
});

// Deletion close event listener
document.getElementById("delete-popup-close").addEventListener("click", (eventInfo) => {
    eventInfo.preventDefault();

    selectedETF = null;
    resetForms();
});


function resetForms() {
    document.getElementById("new-popup").style.display = "none";
    document.getElementById("delete-popup").style.display = "none";
    document.getElementById("update-popup").style.display = "none";
}

function clearETFsTable() {
    let table_body = document.getElementById("etf-table-body");

    while (table_body.firstChild) {
        table_body.removeChild(table_body.firstChild);
    }
    allETFs.length = 0;
}

// Load on page open
document.addEventListener("DOMContentLoaded", () => {
    fetchAndAddETFs()
});

// Re-fetch
document.getElementById("fetch-button").addEventListener("click", () => {
    clearETFsTable();
    fetchAndAddETFs();
});

