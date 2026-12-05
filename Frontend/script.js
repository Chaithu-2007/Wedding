
const API = "http://localhost:1000/api/Wedding-Packages";

document.addEventListener("DOMContentLoaded", getPackages);


// Get Wedding Package Data

function getPackageData() {
    return {
        packageName: document.getElementById("PackageName").value,
        venueType: document.getElementById("VenueType").value,
        decorationType: document.getElementById("DecorationType").value,
        guestCapacity: Number(document.getElementById("guestCapacity").value),
        cateringCost: Number(document.getElementById("CateringCost").value),
        decorationCost: Number(document.getElementById("DecorationCost").value),
        totalPackagePrice: Number(document.getElementById("TotalPackagePrice").value)
    };
}

// Validate Package

function validatePackage(wedding) {

    if (
        !wedding.packageName ||
        !wedding.venueType ||
        !wedding.decorationType ||
        !wedding.guestCapacity ||
        document.getElementById("CateringCost").value === "" ||
        document.getElementById("DecorationCost").value === "" ||
        document.getElementById("TotalPackagePrice").value === ""
    ) {
        alert("Please fill all fields");
        return false;
    }

    return true;
}


// POST - Add Wedding Package

async function addPackage() {

    const wedding = getPackageData();

    if (!validatePackage(wedding)) {
        return;
    }

    try {

        const response = await fetch(API, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(wedding)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Wedding Package Added Successfully");

        clearForm();
        getPackages();

    } catch (error) {
        alert(error.message);
    }

}


// GET - View All Wedding Packages

async function getPackages() {

    try {

        const response = await fetch(API);

        if (!response.ok) {
            throw new Error("Unable to fetch wedding packages");
        }

        const packages = await response.json();

        displayPackages(packages);

    } catch (error) {
        alert(error.message);
    }

}


// GET - View Wedding Package By ID

async function getPackageById(id) {

    try {

        const response = await fetch(`${API}/${id}`);

        if (!response.ok) {
            throw new Error("Wedding package not found");
        }

        const wedding = await response.json();

        editPackage(wedding);

    } catch (error) {
        alert(error.message);
    }

}


// Display Wedding Packages

function displayPackages(packages) {

    const table = document.getElementById("packageTable");

    table.innerHTML = "";

    packages.forEach(wedding => {

        const row = document.createElement("tr");

        const values = [
            wedding.packageid ?? wedding.packageId,
            wedding.PackageName ?? wedding.packageName,
            wedding.VenueType ?? wedding.venueType,
            wedding.DecorationType ?? wedding.decorationType,
            wedding.guestCapacity ?? wedding.GuestCapacity,
            wedding.CateringCost ?? wedding.cateringCost,
            wedding.DecorationCost ?? wedding.decorationCost,
            wedding.TotalPackagePrice ?? wedding.totalPackagePrice
        ];

        values.forEach(value => {

            const cell = document.createElement("td");
            cell.textContent = value ?? "";
            row.appendChild(cell);

        });

        const actionCell = document.createElement("td");

        const id = wedding.packageid ?? wedding.packageId;

        const editButton = document.createElement("button");
        editButton.textContent = "Edit";
        editButton.className = "edit";
        editButton.onclick = () => editPackage(wedding);

        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";
        deleteButton.className = "delete";
        deleteButton.onclick = () => deletePackage(id);

        actionCell.appendChild(editButton);
        actionCell.appendChild(deleteButton);

        row.appendChild(actionCell);

        table.appendChild(row);

    });

}


// Edit Wedding Package

function editPackage(wedding) {

    document.getElementById("packageid").value = wedding.packageid;
    document.getElementById("PackageName").value = wedding.packageName;
    document.getElementById("VenueType").value = wedding.venueType;
    document.getElementById("DecorationType").value = wedding.decorationType;
    document.getElementById("guestCapacity").value = wedding.guestCapacity;
    document.getElementById("CateringCost").value = wedding.cateringCost;
    document.getElementById("DecorationCost").value = wedding.decorationCost;
    document.getElementById("TotalPackagePrice").value = wedding.totalPackagePrice;

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });

}


// PUT - Update Wedding Package

async function updatePackage() {

    const id = document.getElementById("packageid").value;

    if (!id) {
        alert("Please select a package using Edit button");
        return;
    }

    const wedding = getPackageData();

    if (!validatePackage(wedding)) {
        return;
    }

    try {

        const response = await fetch(`${API}/${id}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(wedding)
        });

        if (!response.ok) {
            throw new Error(await response.text());
        }

        alert("Wedding Package Updated Successfully");

        clearForm();
        getPackages();

    } catch (error) {
        alert(error.message);
    }

}


// DELETE - Delete Wedding Package

async function deletePackage(id) {

    if (!confirm("Are you sure you want to delete this package?")) {
        return;
    }

    try {

        const response = await fetch(`${API}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete wedding package");
        }

        alert("Wedding Package Deleted Successfully");

        clearForm();
        getPackages();

    } catch (error) {
        alert(error.message);
    }

}


// CLEAR - Clear Form

function clearForm() {

    document.getElementById("packageid").value = "";
    document.getElementById("PackageName").value = "";
    document.getElementById("VenueType").value = "";
    document.getElementById("DecorationType").value = "";
    document.getElementById("guestCapacity").value = "";
    document.getElementById("CateringCost").value = "";
    document.getElementById("DecorationCost").value = "";
    document.getElementById("TotalPackagePrice").value = "";

}
