async function renderCalendar(){
    try {
        const response = await fetch("/api/calendar/info");
        const data = await response.json();

        monthName = data.month;
        monthName = monthName[0] + monthName.slice(1).toLowerCase();
        year = data.year;

        const spanMonth = document.querySelector("#month-name");
        spanMonth.innerText = monthName + " " +year;

        const dayInMonth = data.daysInMonth;
        const calendarBody = document.querySelector("#calendar-body");

        let tableRow = document.createElement("tr");
        for(let day =1; day<=dayInMonth; day++){
            const tableData = document.createElement("td");
            const btn = document.createElement("button");
            btn.setAttribute("class", "day-btn");
            
            btn.innerText = day
            tableData.appendChild(btn);

            tableRow.appendChild(tableData);
            if(day % 7 == 0 || day == dayInMonth){
                calendarBody.appendChild(tableRow);
                tableRow = document.createElement("tr")
            }
        }
        

    } catch (error) {
        console.log("Gagal mengambil data", error)
    }
}

renderCalendar()