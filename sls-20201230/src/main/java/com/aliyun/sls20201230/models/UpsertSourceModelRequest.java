// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpsertSourceModelRequest extends TeaModel {
    /**
     * <p>The list of elements to create or update. Elements with the exact same type, domain, and name are replaced entirely rather than merged field by field. This operation only writes elements and does not delete any elements.</p>
     * 
     * <strong>example:</strong>
     * <p>[{
     *     &quot;kind&quot;: &quot;log_set&quot;,
     *     &quot;metadata&quot;: {
     *         &quot;name&quot;: &quot;orders_log&quot;,
     *         &quot;domain&quot;: &quot;sls&quot;
     *     }
     * }]</p>
     */
    @NameInMap("elements")
    public java.util.List<java.util.Map<String, ?>> elements;

    public static UpsertSourceModelRequest build(java.util.Map<String, ?> map) throws Exception {
        UpsertSourceModelRequest self = new UpsertSourceModelRequest();
        return TeaModel.build(map, self);
    }

    public UpsertSourceModelRequest setElements(java.util.List<java.util.Map<String, ?>> elements) {
        this.elements = elements;
        return this;
    }
    public java.util.List<java.util.Map<String, ?>> getElements() {
        return this.elements;
    }

}
