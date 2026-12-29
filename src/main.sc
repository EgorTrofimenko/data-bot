require: slotfilling/slotFilling.sc
  module = sys.zb-common
theme: /main

    state: Start
        q!: $regex</start>
        a: Начнём.

    state: /Date
        intent!: /date
        js: getDate()

    state: /Week Day
        intent!: /weekday
        js: getWeekDay()

    state: NoMatch
        event!: noMatch
        a: Извините, я не распознал ваш запрос. Я могу назвать текущую дату и день недели.