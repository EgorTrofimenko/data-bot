require: slotfilling/slotFilling.sc
  module = sys.zb-common
require: utils.js
theme: /main

    state: Start
        q!: $regex</start>
        a: Начнём.

    state: /Date
        intent!: /date
        script:
            $temp.date = getDate();
        a: Сегодня {{$temp.date}}

    state: /Week Day
        intent!: /weekday
        script:
            $temp.weekDay = getWeekDay();
        a: Сегодня {{$temp.weekDay}}

    state: NoMatch
        event!: noMatch
        a: Извините, я не распознал ваш запрос. Я могу назвать текущую дату и день недели.