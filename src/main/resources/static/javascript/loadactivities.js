function activityRequest() { fetch('http://localhost:8080/activiteit')
    .then((response) => response.json())
    .then((json) => fillActivities(json))
    .catch((error) => {
        console.error('Foutje', error)
    })
}

function fillActivities(data) {
    const table = document.querySelector('table')

    data.forEach((e) => {
        const row = document.createElement('tr')
        table.appendChild(row)
        row.insertCell().innerHTML = e.activityName
        row.insertCell().innerHTML = e.minimumParticipants
        row.insertCell().innerHTML = e.maximumParticipants
        const addressCell = row.insertCell()
        row.insertCell().innerHTML = e.price
        row.insertCell().innerHTML = processDateTime(e.startActivity)
        row.insertCell().innerHTML = processDateTime(e.endActivity)
        row.insertCell().innerHTML = e.ageCategory
        row.insertCell().innerHTML = "Nog in te vullen"
        getAddress(e.zipCode, e.houseNumber, addressCell)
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

function processAddress(data, housenumber) {
    console.log(data)
    // console.log(data.message)
    // if (data.message === 'No result for this combination.') {
    //     return "Geen geldig adres"
    // }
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

activityRequest()