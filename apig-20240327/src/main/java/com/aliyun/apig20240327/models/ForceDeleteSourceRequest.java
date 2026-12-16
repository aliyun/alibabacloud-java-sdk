// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ForceDeleteSourceRequest extends TeaModel {
    /**
     * <p>The short-term confirmation token returned by the preview. This parameter is required when dryRun is set to false.</p>
     * 
     * <strong>example:</strong>
     * <p>Zm9yY2UgZGVsZXRlIGRvY3VtZW50YXRpb24gdG9rZW4</p>
     */
    @NameInMap("confirmationToken")
    public String confirmationToken;

    /**
     * <p>Specifies whether to perform a dry run. Valid values:</p>
     * <ul>
     * <li>true: Preview only.</li>
     * <li>false: The user has verified and confirmed the deletion.</li>
     * </ul>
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
