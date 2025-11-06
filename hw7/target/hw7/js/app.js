window.notify = function (message) {
    $.notify(message, {
        position: "right bottom",
        className: "success"
    });
}

window.ajax = function (data, successFunction, $error = null) {
    $.ajax({
        type: "POST",
        url: "",
        dataType: "json",
        data: data,
        success: function (response) {
            successFunction(response);
            if ($error != null && response["error"]) {
                $error.text(response["error"]);
            }
            if (response["redirect"]) {
                location.href = response["redirect"];
            }
        }
    });
}
