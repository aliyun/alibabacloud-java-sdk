// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.drds20160506.models;

import com.aliyun.tea.*;

public class OrderRefundRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public String data;

    public static OrderRefundRequest build(java.util.Map<String, ?> map) throws Exception {
        OrderRefundRequest self = new OrderRefundRequest();
        return TeaModel.build(map, self);
    }

    public OrderRefundRequest setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

}
