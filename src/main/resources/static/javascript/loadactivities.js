const table = document.querySelector('table')
const tablebody = document.querySelector('#tablebody')
const ageCategory = document.querySelector("#age-category")
let data;

function activityRequest() { fetch('http://localhost:8080/activiteit')
    .then((response) => response.json())
    .then((json) => {
        data = json
        fillActivities(data)
    })
    .catch((error) => {
        console.error('Foutje', error)
    })
}

function fillActivities(data) {
    tablebody.innerHTML = ''
    data.forEach((e) => {
        const row = document.createElement('tr')
        row.id = `activity-${e.idActivity}`
        tablebody.appendChild(row)
        row.insertCell().innerHTML = `<a href="http://localhost:8080/activiteit/${e.idActivity}"/>${e.activityName}</a>`
        const amountCell = row.insertCell()
        amountCell.id = `available-places-${e.idActivity}`
        const addressCell = row.insertCell()
        row.insertCell().innerHTML = e.price
        row.insertCell().innerHTML = processDateTime(e.startActivity)
        row.insertCell().innerHTML = processDateTime(e.endActivity)
        row.insertCell().innerHTML = e.ageCategory
        getAddress(e.zipCode, e.houseNumber, addressCell)
        getAmountOfParticipants(e.idActivity, e.maximumParticipants, amountCell)
    })
}

function getAddress(zipcode, housenumber, addresscell) {
    const formData = `postcode=${zipcode}&number=${housenumber}`
    let result

    fetch('https://postcode.tech/api/v1/postcode?'+formData, {
        headers: {
            Authorization: 'Bearer 1d3dc31e-842e-4d3d-b2c8-bcd127cb0232'
        },
    })
        .then((response) => {if (response.status === 200) {
            return response.json()
        } else {
            addresscell.innerHTML = "Geen adres gevonden"
        }
        })
        .then((json) => {
            result = processAddress(json, housenumber)
            addresscell.innerHTML = result
        })
        .catch((error) => {
            console.error('Foutje', error)
        })
}

function getAmountOfParticipants(idActivity, maximumparticipants, amountcell) {
    let result;
    fetch(`http://localhost:8080/activiteit/${idActivity}/deelnemers/aantal`)
        .then((response) => { return response.json()})
        .then((json) => {
            result = `${maximumparticipants - json} / ${maximumparticipants}`
            amountcell.innerHTML = result
        })
        .catch((error) => {
            console.error('Foutje', error)
        })

}

function processAddress(data, housenumber) {
    return `${data.street} ${housenumber}`
}

function processDateTime(datetime) {
    const date = new Date(datetime)
    const options = {
        weekday: 'long',
        year: 'numeric',
        month: 'long',
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
    };
    return date.toLocaleString('nl-NL', options)
}

// Sorting function
const getCellValue = (tr, idx) => tr.children[idx].innerText;
const comparer = (idx, asc) => (a, b) => ((v1, v2) =>
        v1 !== '' && v2 !== '' && !isNaN(v1) && !isNaN(v2) ? v1 - v2 : v1.toString().localeCompare(v2)
        )(getCellValue(asc ? a : b, idx), getCellValue(asc ? b : a, idx));

document.querySelectorAll('th')
    .forEach(th => th.addEventListener('click', (() => {
    Array.from(tablebody.querySelectorAll('tr:nth-child(n+1)'))
        .sort(comparer(Array.from(th.parentNode.children).indexOf(th), this.asc = !this.asc))
        .forEach(tr => tablebody.appendChild(tr) );
    })))

ageCategory.addEventListener("change", () => {
    const value = ageCategory.value
    const filteredData = data.filter(item => item['ageCategory'] === value)
    fillActivities(filteredData)
})

document.querySelector("#reset-button").addEventListener('click', () => {
    clearFilter()
})

function clearFilter() {
    ageCategory.value = ""
    fillActivities(data)
}

activityRequest()