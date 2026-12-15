// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudfw20171207.models;

import com.aliyun.tea.*;

public class DeleteTlsInspectRuleRequest extends TeaModel {
    /**
     * <p>The ID of the TLS inspection policy.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>tir-ed0db721f*****ab262</p>
     */
    @NameInMap("TlsInspectRuleId")
    public String tlsInspectRuleId;

    public static DeleteTlsInspectRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteTlsInspectRuleRequest self = new DeleteTlsInspectRuleRequest();
        return TeaModel.build(map, self);
    }

    public DeleteTlsInspectRuleRequest setTlsInspectRuleId(String tlsInspectRuleId) {
        this.tlsInspectRuleId = tlsInspectRuleId;
        return this;
    }
    public String getTlsInspectRuleId() {
        return this.tlsInspectRuleId;
    }

}
