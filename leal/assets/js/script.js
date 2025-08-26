document.addEventListener('DOMContentLoaded', function() {
            const toggleSidebar = document.getElementById('toggleSidebar');
            const sidebar = document.getElementById('sidebar');
            
            toggleSidebar.addEventListener('click', function() {
                sidebar.classList.toggle('sidebar-collapsed');
                
                if (sidebar.classList.contains('sidebar-collapsed')) {
                    toggleSidebar.innerHTML = '<i class="fas fa-chevron-right expand-btn"></i>';
                } else {
                    toggleSidebar.innerHTML = '<i class="fas fa-chevron-left expand-btn"></i><span class="nav-text ml-2">Recolher</span>';
                }
            });
            
            // Simulate active menu item
            const menuItems = document.querySelectorAll('#sidebar ul li a');
            menuItems.forEach(item => {
                item.addEventListener('click', function(e) {
                    
                    menuItems.forEach(i => i.classList.remove('bg-blue-700'));
                    this.classList.add('bg-blue-700');
                });
            });
        });
        document.addEventListener('DOMContentLoaded', function () {
    // ... sidebar script aqui ...

    // Agendador
    const form = document.getElementById('form-agendamento');
    const lista = document.getElementById('lista-agendamentos');
    const agendamentos = [];

    form.addEventListener('submit', function (e) {
      e.preventDefault();

      const data = document.getElementById('data').value;
      const hora = document.getElementById('hora').value;
      const nome = document.getElementById('nome').value;

      const dataHora = `${data} ${hora}`;

      // Verifica se já está agendado
      const existe = agendamentos.find(item => item.dataHora === dataHora);
      if (existe) {
        alert('Este horário já está agendado. Por favor, escolha outro.');
        return;
      }

      // Adiciona novo agendamento
      agendamentos.push({ dataHora, nome });

      // Atualiza a lista
      atualizarLista();

      // Limpa campos
      form.reset();
    });

    function atualizarLista() {
      lista.innerHTML = '';
      agendamentos.forEach(ag => {
        const li = document.createElement('li');
        li.className = 'bg-white shadow p-3 rounded border flex justify-between items-center';
        li.innerHTML = `<span><strong>${ag.dataHora}</strong> - ${ag.nome}</span>`;
        lista.appendChild(li);
      });
    }
  });

   document.addEventListener('DOMContentLoaded', function() {
            // Initialize variables
            let currentDate = new Date();
            let bookings = JSON.parse(localStorage.getItem('meetingRoomBookings')) || [];
            
            // DOM Elements
            const calendarDays = document.getElementById('calendarDays');
            const currentMonthElement = document.getElementById('currentMonth');
            const prevMonthBtn = document.getElementById('prevMonth');
            const nextMonthBtn = document.getElementById('nextMonth');
            const timeSlots = document.getElementById('timeSlots');
            const selectedDateDisplay = document.getElementById('selectedDateDisplay');
            const bookingsList = document.getElementById('bookingsList');
            const noBookingsMessage = document.getElementById('noBookingsMessage');
            const bookingModal = document.getElementById('bookingModal');
            const openBookingBtn = document.getElementById('openBookingBtn');
            const closeModalBtn = document.getElementById('closeModalBtn');
            const cancelBookingBtn = document.getElementById('cancelBookingBtn');
            const bookingForm = document.getElementById('bookingForm');
            const confirmationModal = document.getElementById('confirmationModal');
            const closeConfirmationBtn = document.getElementById('closeConfirmationBtn');
            const confirmationMessage = document.getElementById('confirmationMessage');
            const bookingDateInput = document.getElementById('bookingDate');
            const bookingTimeSelect = document.getElementById('bookingTime');
            
            // Generate calendar for current month
            generateCalendar(currentDate.getFullYear(), currentDate.getMonth());
            
            // Event Listeners
            prevMonthBtn.addEventListener('click', () => {
                currentDate.setMonth(currentDate.getMonth() - 1);
                generateCalendar(currentDate.getFullYear(), currentDate.getMonth());
            });
            
            nextMonthBtn.addEventListener('click', () => {
                currentDate.setMonth(currentDate.getMonth() + 1);
                generateCalendar(currentDate.getFullYear(), currentDate.getMonth());
            });
            
            openBookingBtn.addEventListener('click', () => {
                const today = new Date();
                const formattedDate = today.toISOString().split('T')[0];
                bookingDateInput.value = formattedDate;
                bookingModal.classList.remove('modal-hidden');
                bookingModal.classList.add('modal-visible');
            });
            
            closeModalBtn.addEventListener('click', closeModal);
            cancelBookingBtn.addEventListener('click', closeModal);
            
            bookingForm.addEventListener('submit', (e) => {
    e.preventDefault();

    const date = bookingDateInput.value;
    const time = bookingTimeSelect.value;
    const participants = document.getElementById('bookingParticipants').value;
    const purpose = document.getElementById('bookingPurpose').value;

    // Verifica se já existe um agendamento para a mesma data e hora
    const existe = bookings.find(booking => booking.date === date && booking.time === time);
    if (existe) {
        alert(`Este horário (${formatDate(date)} às ${time}) já está agendado. Por favor, selecione outro.`);
        return;
    }

    const newBooking = {
        id: Date.now(),
        date: date,
        time: time,
        endTime: calculateEndTime(time),
        participants: participants,
        purpose: purpose,
        status: 'confirmed'
    };

    bookings.push(newBooking);
    saveBookings();
    updateBookingsList();

    // Mostrar confirmação
    confirmationMessage.textContent = `Sua reunião foi agendada para ${formatDate(date)} às ${time}.`;
    confirmationModal.classList.remove('hidden');
    bookingModal.classList.remove('modal-visible');
    bookingModal.classList.add('modal-hidden');

    bookingForm.reset();
});
            
            closeConfirmationBtn.addEventListener('click', () => {
                confirmationModal.classList.add('hidden');
            });
            
            // Functions
            function generateCalendar(year, month) {
                calendarDays.innerHTML = '';
                
                const firstDay = new Date(year, month, 1);
                const lastDay = new Date(year, month + 1, 0);
                const daysInMonth = lastDay.getDate();
                const startingDay = firstDay.getDay();
                
                currentMonthElement.textContent = `${getMonthName(month)} ${year}`;
                
                // Add empty cells for days before the first day of the month
                for (let i = 0; i < startingDay; i++) {
                    const emptyDay = document.createElement('div');
                    emptyDay.className = 'h-10';
                    calendarDays.appendChild(emptyDay);
                }
                
                // Add days of the month
                for (let day = 1; day <= daysInMonth; day++) {
                    const dayElement = document.createElement('div');
                    dayElement.className = 'h-10 flex items-center justify-center rounded-full cursor-pointer hover:bg-gray-200 calendar-day';
                    dayElement.textContent = day;
                    
                    const dateStr = `${year}-${String(month + 1).padStart(2, '0')}-${String(day).padStart(2, '0')}`;
                    dayElement.dataset.date = dateStr;
                    
                    // Check if day has bookings
                    const dayBookings = bookings.filter(b => b.date === dateStr);
                    if (dayBookings.length > 0) {
                        dayElement.classList.add('booked');
                    }
                    
                    dayElement.addEventListener('click', () => {
                        if (!dayElement.classList.contains('booked')) {
                            // Remove selected class from all days
                            document.querySelectorAll('.calendar-day').forEach(day => {
                                day.classList.remove('selected');
                            });
                            
                            // Add selected class to clicked day
                            dayElement.classList.add('selected');
                            
                            // Show time slots for selected day
                            showTimeSlots(dateStr);
                        }
                    });
                    
                    calendarDays.appendChild(dayElement);
                }
            }
            
            function showTimeSlots(date) {
                selectedDateDisplay.innerHTML = `
                    <p class="text-blue-800 font-medium">Horários disponíveis para <span class="font-bold">${formatDate(date)}</span></p>
                `;
                
                timeSlots.innerHTML = '';
                
                const timeSlotsData = [
                    { time: '08:00', available: true },
                    { time: '09:00', available: true },
                    { time: '10:00', available: true },
                    { time: '11:00', available: true },
                    { time: '13:00', available: true },
                    { time: '14:00', available: true },
                    { time: '15:00', available: true },
                    { time: '16:00', available: true }
                ];
                
                // Check which time slots are already booked
                const dateBookings = bookings.filter(b => b.date === date);
                dateBookings.forEach(booking => {
                    const slotIndex = timeSlotsData.findIndex(slot => slot.time === booking.time);
                    if (slotIndex !== -1) {
                        timeSlotsData[slotIndex].available = false;
                    }
                });
                
                // Create time slot elements
                timeSlotsData.forEach(slot => {
                    const slotElement = document.createElement('div');
                    slotElement.className = `py-2 px-3 rounded-md text-center cursor-pointer ${slot.available ? 'bg-gray-100 hover:bg-blue-100' : 'booked'}`;
                    slotElement.textContent = `${slot.time} - ${calculateEndTime(slot.time)}`;
                    slotElement.dataset.time = slot.time;
                    
                    if (slot.available) {
                        slotElement.addEventListener('click', () => {
                            // Remove selected class from all slots
                            document.querySelectorAll('#timeSlots > div:not(.booked)').forEach(slot => {
                                slot.classList.remove('selected', 'bg-blue-600', 'text-white');
                            });
                            
                            // Add selected class to clicked slot
                            slotElement.classList.add('selected', 'bg-blue-600', 'text-white');
                            
                            // Open booking modal with prefilled data
                            bookingDateInput.value = date;
                            bookingTimeSelect.value = slot.time;
                            bookingModal.classList.remove('modal-hidden');
                            bookingModal.classList.add('modal-visible');
                        });
                    }
                    
                    timeSlots.appendChild(slotElement);
                });
            }
            
            function updateBookingsList() {
                if (bookings.length === 0) {
                    noBookingsMessage.classList.remove('hidden');
                    bookingsList.innerHTML = '';
                    return;
                }
                
                noBookingsMessage.classList.add('hidden');
                bookingsList.innerHTML = '';
                
                // Sort bookings by date and time
                bookings.sort((a, b) => {
                    const dateA = new Date(`${a.date}T${a.time}`);
                    const dateB = new Date(`${b.date}T${b.time}`);
                    return dateA - dateB;
                });
                
                bookings.forEach(booking => {
                    const row = document.createElement('tr');
                    row.className = 'border-b border-gray-200 hover:bg-gray-50';
                    row.innerHTML = `
                        <td class="py-3 px-6">${formatDate(booking.date)}</td>
                        <td class="py-3 px-6">${booking.time} - ${booking.endTime}</td>
                        <td class="py-3 px-6">1 hora</td>
                        <td class="py-3 px-6">${booking.participants}</td>
                        <td class="py-3 px-6">
                            <button class="text-red-500 hover:text-red-700 cancel-booking" data-id="${booking.id}">
                                <i class="fas fa-trash-alt"></i>
                            </button>
                        </td>
                    `;
                    bookingsList.appendChild(row);
                });
                
                // Add event listeners to cancel buttons
                document.querySelectorAll('.cancel-booking').forEach(button => {
                    button.addEventListener('click', (e) => {
                        const bookingId = parseInt(e.currentTarget.dataset.id);
                        cancelBooking(bookingId);
                    });
                });
            }
            
            function cancelBooking(id) {
                if (confirm('Tem certeza que deseja cancelar este agendamento?')) {
                    bookings = bookings.filter(booking => booking.id !== id);
                    saveBookings();
                    updateBookingsList();
                    generateCalendar(currentDate.getFullYear(), currentDate.getMonth());
                    
                    // If we were showing time slots for a day that had this booking, refresh them
                    const selectedDay = document.querySelector('.calendar-day.selected');
                    if (selectedDay) {
                        showTimeSlots(selectedDay.dataset.date);
                    }
                }
            }
            
            function saveBookings() {
                localStorage.setItem('meetingRoomBookings', JSON.stringify(bookings));
            }
            
            function closeModal() {
                bookingModal.classList.remove('modal-visible');
                bookingModal.classList.add('modal-hidden');
            }
            
            function getMonthName(month) {
                const months = ['Janeiro', 'Fevereiro', 'Março', 'Abril', 'Maio', 'Junho', 'Julho', 'Agosto', 'Setembro', 'Outubro', 'Novembro', 'Dezembro'];
                return months[month];
            }
            
            function formatDate(dateStr) {
                const date = new Date(dateStr);
                return date.toLocaleDateString('pt-BR', { day: '2-digit', month: '2-digit', year: 'numeric' });
            }
            
            function calculateEndTime(startTime) {
                const [hours, minutes] = startTime.split(':').map(Number);
                let endHours = hours + 1;
                if (endHours > 23) endHours = 0;
                return `${String(endHours).padStart(2, '0')}:${String(minutes).padStart(2, '0')}`;
            }
            
            // Initialize bookings list
            updateBookingsList();
            
            // Set minimum date for booking form to today
            const today = new Date();
            const formattedToday = today.toISOString().split('T')[0];
            bookingDateInput.min = formattedToday;
        });