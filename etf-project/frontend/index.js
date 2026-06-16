const BACKEND_URL = "http://localhost:8080/etfs"
const allETFs = [];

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

    editBtnTD.innerHTML = `<button class="btn btn-primary p-1" id="EDIT-${etf.id}">Edit</button>`;
    delBtnTD.innerHTML = `<button class="btn btn-secondary p-1" id="DEL-${etf.id}">Delete</button>`;


    tr.appendChild(nameTD);
    tr.appendChild(tickerTD);
    tr.appendChild(expense_ratioTD);
    tr.appendChild(asset_classTD);
    tr.appendChild(net_asset_valueTD);
    tr.appendChild(assets_under_managementTD);
    tr.appendChild(number_of_holdingsTD);
    tr.appendChild(inception_dateTD);
    tr.appendChild(editBtnTD);
    tr.appendChild(delBtnTD);
    tr.setAttribute("id", `TR-${etf.id}`)

    let tableBody = document.getElementById("etf-table-body");
    tableBody.appendChild(tr);

    allETFs.push(etf);
}

let xhr = new XMLHttpRequest();

document.addEventListener("DOMContentLoaded", () => {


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

});

