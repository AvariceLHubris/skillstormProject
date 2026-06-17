const BACKEND_URL = "http://localhost:8080/etfs"
const allETFs = [];

const addStylingClassToElement = (element, stylingClass) => {
    element.classList.add(stylingClass);
}

const addETFToTable = (etf) => {

    let tr = document.createElement("tr");
    let nameTD = document.createElement("td");
    let tickerTD = document.createElement("td");
    let expense_ratioTD = document.createElement("td");
    let asset_classTD = document.createElement("td");
    let net_asset_valueTD = document.createElement("td");
    let assets_under_managementTD = document.createElement("td");
    let number_of_holdingsTD = document.createElement("td");
    let inception_dateTD = document.createElement("td");

    let buttonGroupTD = document.createElement("div")
    let editBtnTD = document.createElement("td");
    let delBtnTD = document.createElement("td");

    nameTD.innerText = etf.name;
    tickerTD.innerText = etf.ticker;
    expense_ratioTD.innerText = etf.expenseRatio;
    asset_classTD.innerText = etf.assetClass;
    net_asset_valueTD.innerText = etf.netAssetValue;
    assets_under_managementTD.innerText = etf.assetsUnderManagement;
    number_of_holdingsTD.innerText = etf.numberOfHoldings;
    inception_dateTD.innerText = etf.inception_date;

    editBtnTD.innerHTML = `<button class="rounded-md bg-yellow-500 px-1.5 py-1.5 text-sm font-semibold text-white shadow-xs hover:bg-ash-grey-300 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-indigo-500 cursor-pointer" id="EDIT-${etf.id}" onclick="editETF()">Edit</button>`;
    delBtnTD.innerHTML = `<button class="rounded-md bg-red-800 px-1.5 py-1.5 text-sm font-semibold text-white shadow-xs hover:bg-ash-grey-300 focus-visible:outline-2 focus-visible:outline-offset-2 focus-visible:outline-indigo-500 cursor-pointer" id="DEL-${etf.id}" onclick="deleteETF()">Delete</button>`;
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

