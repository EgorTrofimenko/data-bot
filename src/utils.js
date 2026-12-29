function getDate() {
    var now = new Date();
    var dd = ('0' + now.getUTCDate()).slice(-2);
    var mm = ('0' + (now.getUTCMonth() + 1)).slice(-2);
    var yyyy = now.getUTCFullYear();
    return dd + '.' + mm + '.' + yyyy;
}

function getWeekDay() {
    var days = ['Воскресенье', 'Понедельник', 'Вторник', 'Среда', 'Четверг', 'Пятница', 'Суббота'];
    return days[new Date().getUTCDay()];
}