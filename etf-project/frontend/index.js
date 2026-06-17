const BACKEND_URL = new URL("http://localhost:8080/etfs")
const allETFs = [];

const addStylingClassToElement = (element, stylingClass) => {
    element.classList.add(stylingClass);
}

function nFormatter(num, digits) {
    const lookup = [
        { value: 1, symbol: "" },
        { value: 1e3, symbol: "K" },
        { value: 1e6, symbol: "Mil." },
        { value: 1e9, symbol: "Bil." },
    ];
    const regexp = /\.0+$|(?<=\.[0-9]*[1-9])0+$/;
    const item = lookup.findLast(item => num >= item.value);
    return "$".concat(item ? (num / item.value).toFixed(digits).replace(regexp, "").concat(" ").concat(item.symbol) : "0");
}

const addETFToTable = (etf) => {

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
    tickerTD.innerText = etf.ticker;
    expense_ratioTD.innerText = new Intl.NumberFormat("us-EN", { style: "percent", minimumFractionDigits: 2 }).format(etf.expenseRatio);
    asset_classTD.innerText = etf.assetClass;
    net_asset_valueTD.innerText = new Intl.NumberFormat("us-EN", { style: "currency", currency: "USD" }).format(
        etf.netAssetValue,
    );
    assets_under_managementTD.innerText = nFormatter(etf.assetsUnderManagement, 4);
    number_of_holdingsTD.innerText = etf.numberOfHoldings;
    inception_dateTD.innerText = etf.inception_date;

    editBtnTD.innerHTML = `<button class="rounded-md bg-yellow-500 ml-2 px-1.5 py-1.5 text-sm font-semibold text-white shadow-xs hover:bg-yellow-700 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-indigo-500 cursor-pointer" id="EDIT-${etf.id}" onclick="editETF()">Edit</button>`;
    delBtnTD.innerHTML = `<button class="rounded-md bg-red-800 mr-1 px-1.5 py-1.5 text-sm font-semibold text-white shadow-xs hover:bg-red-950 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-indigo-500 cursor-pointer" id="DEL-${etf.id}" command="show-modal" commandfor="delete-dialog">Delete</button>`;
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

    let tableBody = document.getElementById("etf-table-body");
    tableBody.appendChild(tr);

    allETFs.push(etf);
}

function fetchAndAddETFs() {

    let xhr = new XMLHttpRequest();

    xhr.onreadystatechange = () => {
        // 4 -> Request completed.
        if (xhr.readyState === 4) {
            let etfs = JSON.parse(xhr.responseText);

            console.log(etfs);

            etfs.forEach(etf => addETFToTable(etf));
        }
    };

    xhr.open("GET", BACKEND_URL);
    xhr.send();

}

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

            if (Array.isArray(data)) {
                data.forEach(etf => addETFToTable(etf));
            }
            else {
                addETFToTable(data);
            }
        })
        .catch(error => {
            console.error(`Error on search (mode: '${searchMode}'):  ${error}`);
        })

});

function editETF() {
    console.log("hi");
}

function deleteETF() {
    console.log("bye");
}

function clearETFsTable() {
    let table_body = document.getElementById("etf-table-body");

    while (table_body.firstChild) {
        table_body.removeChild(table_body.firstChild);
    }
    allETFs.length = 0;
}

document.addEventListener("DOMContentLoaded", () => {
    fetchAndAddETFs()
});

document.getElementById("fetch-button").addEventListener("click", () => {
    clearETFsTable();
    fetchAndAddETFs();
});

document.getElementById("new-movie-form").addEventListener("submit",
    (eventinfo) => {
        eventinfo.preventDefault();

        let input = new FormData(document.getElementById("new-movie-form"));

        const newMov = {
            title: input.get("new-movie-title"),
            rating: input.get("new-movie-rating"),
            genre: input.get("new-movie-genre"),
            director: {
                firstName: input.get("new-movie-firstname"),
                lastName: input.get("new-movie-lastname")
            }
        };

        fetch(BACKEND_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(newMov)
        })
            .then((httpresponse) => {
                if (httpresponse.status === 201) { return httpresponse.json(); }
            })
            .then((httpresponse) => {
                const movieData = httpresponse.json();
                addETFToTable(movieData);

            }).catch((error) => {
                console.error("Oh noes!!!");
            });

    });
