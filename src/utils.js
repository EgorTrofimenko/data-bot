function getDate() {
    var now = new Date();
    now.setUTCDate(now.getUTCDate() + 1);
    var dd = ('0' + now.getUTCDate()).slice(-2);
    var mm = ('0' + (now.getUTCMonth() + 1)).slice(-2);
    var yyyy = now.getUTCFullYear();
    return dd + '.' + mm + '.' + yyyy;
}

function getWeekDay() {
    var days = ['Sunday', 'Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday', 'Saturday'];
    return days[new Date().getUTCDay()];
}