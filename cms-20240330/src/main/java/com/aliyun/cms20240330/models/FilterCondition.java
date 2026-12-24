// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class FilterCondition extends TeaModel {
    @NameInMap("field")
    public String field;

    @NameInMap("op")
    public String op;

    @NameInMap("value")
    public String value;

    public static FilterCondition build(java.util.Map<String, ?> map) throws Exception {
        FilterCondition self = new FilterCondition();
        return TeaModel.build(map, self);
    }

    public FilterCondition setField(String field) {
        this.field = field;
        return this;
    }
    public String getField() {
        return this.field;
    }

    public FilterCondition setOp(String op) {
        this.op = op;
        return this;
    }
    public String getOp() {
        return this.op;
    }

    public FilterCondition setValue(String value) {
        this.value = value;
        return this;
    }
    public String getValue() {
        return this.value;
    }

}
