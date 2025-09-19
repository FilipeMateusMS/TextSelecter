package select;

class FilterWrapper {
    TextProcessor processor;
    LogicOp logic;

    FilterWrapper(TextProcessor processor, LogicOp logic) {
        this.processor = processor;
        this.logic = logic;
    }
}