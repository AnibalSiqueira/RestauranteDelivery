function applyMask(input, mask) {
    input.addEventListener('input', function (e) {
        let value = e.target.value.replace(/\D/g, '');
        let result = '';
        let maskIndex = 0;
        let valueIndex = 0;

        while (maskIndex < mask.length && valueIndex < value.length) {
            if (mask[maskIndex] === '0') {
                result += value[valueIndex];
                valueIndex++;
            } else {
                result += mask[maskIndex];
                if (value[valueIndex] === mask[maskIndex]) valueIndex++;
            }
            maskIndex++;
        }

        e.target.value = result;
    });
}
document.addEventListener('DOMContentLoaded', function () {
    applyMask(document.getElementById('cnpj_fornecedor'), '00.000.000/0000-00');
    applyMask(document.getElementById('telefone_fornecedor'), '(00) 00000-0000');
});