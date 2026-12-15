// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpsertContextModelRequest extends TeaModel {
    /**
     * <p>The list of elements to be created or updated. Elements with the exact same type, domain, and name are replaced entirely rather than merged field by field. This operation only writes elements and does not delete any existing elements.</p>
     * 
     * <strong>example:</strong>
     * <p>[{
     *     &quot;kind&quot;: &quot;log_set&quot;,
     *     &quot;metadata&quot;: {
     *         &quot;name&quot;: &quot;orders_log&quot;,
     *         &quot;domain&quot;: &quot;sls&quot;
     *     },
     *     &quot;spec&quot;: {
     *         &quot;fields&quot;: [{
     *             &quot;name&quot;: &quot;order_id&quot;,
     *             &quot;type&quot;: &quot;string&quot;
     *         }, {
     *             &quot;name&quot;: &quot;amount&quot;,
     *             &quot;type&quot;: &quot;double&quot;
     *         }]
     *     }
     * }]</p>
     */
    @NameInMap("elements")
    public java.util.List<java.util.Map<String, ?>> elements;

    public static UpsertContextModelRequest build(java.util.Map<String, ?> map) throws Exception {
        UpsertContextModelRequest self = new UpsertContextModelRequest();
        return TeaModel.build(map, self);
    }

    public UpsertContextModelRequest setElements(java.util.List<java.util.Map<String, ?>> elements) {
        this.elements = elements;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getElements() {
        return this.elements;
    }

}
