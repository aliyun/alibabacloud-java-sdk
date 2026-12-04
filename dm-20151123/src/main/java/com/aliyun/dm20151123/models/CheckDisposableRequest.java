// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class CheckDisposableRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p><a href="mailto:Txxxxm@xxxx.com">Txxxxm@xxxx.com</a></p>
     */
    @NameInMap("Email")
    public String email;

    /**
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("Timeout")
    public Long timeout;

    public static CheckDisposableRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckDisposableRequest self = new CheckDisposableRequest();
        return TeaModel.build(map, self);
    }

    public CheckDisposableRequest setEmail(String email) {
        this.email = email;
        return this;
    }
    public String getEmail() {
        return this.email;
    }

    public CheckDisposableRequest setTimeout(Long timeout) {
        this.timeout = timeout;
        return this;
    }
    public Long getTimeout() {
        return this.timeout;
    }

}
