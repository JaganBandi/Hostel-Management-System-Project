// ======================================
// CampusStay - Rooms Page JavaScript
// ======================================

function showRoomDetails(roomNumber) {

    let details = "";

    switch (roomNumber) {

        case "Room A-101":
            details =
                "🏠 Room A-101\n\n" +
                "Floor : 1st Floor\n" +
                "Capacity : 4 Students\n" +
                "Occupied : 3 Students\n" +
                "Available Beds : 1\n\n" +
                "Status : Available";
            break;

        case "Room A-102":
            details =
                "🏠 Room A-102\n\n" +
                "Floor : 1st Floor\n" +
                "Capacity : 4 Students\n" +
                "Occupied : 4 Students\n" +
                "Available Beds : 0\n\n" +
                "Status : Full";
            break;

        case "Room B-201":
            details =
                "🏠 Room B-201\n\n" +
                "Floor : 2nd Floor\n" +
                "Capacity : 3 Students\n" +
                "Occupied : 2 Students\n" +
                "Available Beds : 1\n\n" +
                "Status : Available";
            break;

        case "Room B-202":
            details =
                "🏠 Room B-202\n\n" +
                "Floor : 2nd Floor\n" +
                "Capacity : 2 Students\n" +
                "Occupied : 2 Students\n" +
                "Available Beds : 0\n\n" +
                "Status : Full";
            break;

        case "Room C-301":
            details =
                "🏠 Room C-301\n\n" +
                "Floor : 3rd Floor\n" +
                "Capacity : 5 Students\n" +
                "Occupied : 4 Students\n" +
                "Available Beds : 1\n\n" +
                "Status : Available";
            break;

        case "Room C-302":
            details =
                "🏠 Room C-302\n\n" +
                "Floor : 3rd Floor\n" +
                "Capacity : 3 Students\n" +
                "Occupied : 1 Student\n" +
                "Available Beds : 2\n\n" +
                "Status : Available";
            break;

        default:
            details = "Room details not found.";
    }

    alert(details);
}