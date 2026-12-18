// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ForceDeleteSourceRequest extends TeaModel {
    /**
     * <p>The short-lived confirmation token returned by the preview. This parameter is required when dryRun is set to false.</p>
     * 
     * <strong>example:</strong>
     * <p>Zm9yY2UgZGVsZXRlIGRvY3VtZW50YXRpb24gdG9rZW4</p>
     */
    @NameInMap("confirmationToken")
    public String confirmationToken;

    /**
     * <p>Specifies whether to run in preview mode. A value of true indicates preview only. A value of false indicates that the user has verified and confirmed the deletion.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("dryRun")
    public Boolean dryRun;

    public static ForceDeleteSourceRequest build(java.util.Map<String, ?> map) throws Exception {
        ForceDeleteSourceRequest self = new ForceDeleteSourceRequest();
        return TeaModel.build(map, self);
    }

    public ForceDeleteSourceRequest setConfirmationToken(String confirmationToken) {
        this.confirmationToken = confirmationToken;
        return this;
    }
    public String getConfirmationToken() {
        return this.confirmationToken;
    }

    public ForceDeleteSourceRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

}
