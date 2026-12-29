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
            utils.getDate()

    state: /Week Day
        intent!: /weekday
        script:
            utils.getWeekDay()

    state: NoMatch
        event!: noMatch
        a: Извините, я не распознал ваш запрос. Я могу назвать текущую дату и день недели.