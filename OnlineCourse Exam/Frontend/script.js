const API = "http://localhost:3005/api/course-reviews";

function getFormData() {

    return {
        studentName:
            document.getElementById("studentName").value,

        courseName:
            document.getElementById("courseName").value,

        instructorName:
            document.getElementById("instructorName").value,

        rating:
            parseInt(document.getElementById("rating").value),

        reviewTitle:
            document.getElementById("reviewTitle").value,

        reviewDescription:
            document.getElementById("reviewDescription").value,

        reviewDate:
            document.getElementById("reviewDate").value,

        recommendationStatus:
            document.getElementById("recommendationStatus").value === "true"
    };
}

async function addCourse() {

    const course = getFormData();

    await fetch(API, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(course)
    });

    alert("Added Successfully");

    getCourses();
    clearForm();
}

async function getCourses() {

    const response = await fetch(API);

    const data = await response.json();

    let rows = "";

    data.forEach(course => {

        rows += `
        <tr>
            <td>${course.reviewId}</td>
            <td>${course.studentName}</td>
            <td>${course.courseName}</td>
            <td>${course.instructorName}</td>
            <td>${course.rating}</td>
            <td>${course.reviewTitle}</td>
            <td>${course.reviewDescription}</td>
            <td>${course.reviewDate}</td>
            <td>${course.recommendationStatus}</td>

            <td>

                <button
                class="edit-btn"
                onclick="editCourse(${course.reviewId})">
                Edit
                </button>

                <button
                class="delete-btn"
                onclick="deleteCourse(${course.reviewId})">
                Delete
                </button>

            </td>

        </tr>
        `;
    });

    document.getElementById("tableBody").innerHTML = rows;
}

async function editCourse(id) {

    const response =
        await fetch(`${API}/${id}`);

    const course =
        await response.json();

    document.getElementById("reviewId").value =
        course.reviewId;

    document.getElementById("studentName").value =
        course.studentName;

    document.getElementById("courseName").value =
        course.courseName;

    document.getElementById("instructorName").value =
        course.instructorName;

    document.getElementById("rating").value =
        course.rating;

    document.getElementById("reviewTitle").value =
        course.reviewTitle;

    document.getElementById("reviewDescription").value =
        course.reviewDescription;

    document.getElementById("reviewDate").value =
        course.reviewDate;

    document.getElementById("recommendationStatus").value =
        course.recommendationStatus;
}

async function updateCourse() {

    const id =
        document.getElementById("reviewId").value;

    if (!id) {
        alert("Select a record first");
        return;
    }

    const course =
        getFormData();

    await fetch(`${API}/${id}`, {

        method: "PUT",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(course)
    });

    alert("Updated Successfully");

    getCourses();
    clearForm();
}

async function deleteCourse(id) {

    if (!confirm("Delete the review?"))
        return;

    await fetch(`${API}/${id}`, {
        method: "DELETE"
    });

    alert("Deleted Successfully");

    getCourses();
}

function clearForm() {

    document.getElementById("reviewId").value = "";

    document.getElementById("studentName").value = "";

    document.getElementById("courseName").value = "";

    document.getElementById("instructorName").value = "";

    document.getElementById("rating").value = "";

    document.getElementById("reviewTitle").value = "";

    document.getElementById("reviewDescription").value = "";

    document.getElementById("reviewDate").value = "";

    document.getElementById("recommendationStatus").value = "true";
}

getCourses();