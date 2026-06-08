// Select all menu buttons and content sections
const menuButtons = document.querySelectorAll('.menu-btn');
const tabContents = document.querySelectorAll('.tab-content');

// Add a click event listener to each button
menuButtons.forEach(button => {
    button.addEventListener('click', () => {

        // 1. Remove 'active' class from all buttons
        menuButtons.forEach(btn => btn.classList.remove('active'));

        // 2. Add 'active' class to the clicked button
        button.classList.add('active');

        // 3. Hide all content sections
        tabContents.forEach(content => content.classList.remove('active'));

        // 4. Show the specific content section linked to the button
        const targetId = button.getAttribute('data-target');
        document.getElementById(targetId).classList.add('active');
    });
});