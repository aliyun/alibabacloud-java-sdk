// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class TokenSettings extends TeaModel {
    /**
     * <p>Specifies whether to allow cross-account access by using a shared link.</p>
     */
    @NameInMap("EnableCrossAccountAccess")
    public Boolean enableCrossAccountAccess;

    /**
     * <p>Specifies whether to allow downloading task logs by using a shared link.</p>
     */
    @NameInMap("EnableLogDownloadJob")
    public Boolean enableLogDownloadJob;

    /**
     * <p>Specifies the purpose of the token. This parameter takes effect only when TargetType is set to tensorboard. Valid values:</p>
     * <ul>
     * <li>Share: Used to share TensorBoard task information. It allows querying TensorBoard task details but does not allow access to the TensorBoard page. This is the default value.</li>
     * <li>Access: Used to log on to and access the TensorBoard page. The token can be used for logon within 15 minutes after it is issued, and the access validity period is 24 hours after issuance.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Access</p>
     */
    @NameInMap("ShareType")
    public String shareType;

    public static TokenSettings build(java.util.Map<String, ?> map) throws Exception {
        TokenSettings self = new TokenSettings();
        return TeaModel.build(map, self);
    }

    public TokenSettings setEnableCrossAccountAccess(Boolean enableCrossAccountAccess) {
        this.enableCrossAccountAccess = enableCrossAccountAccess;
        return this;
    }
    public Boolean getEnableCrossAccountAccess() {
        return this.enableCrossAccountAccess;
    }

    public TokenSettings setEnableLogDownloadJob(Boolean enableLogDownloadJob) {
        this.enableLogDownloadJob = enableLogDownloadJob;
        return this;
    }
    public Boolean getEnableLogDownloadJob() {
        return this.enableLogDownloadJob;
    }

    public TokenSettings setShareType(String shareType) {
        this.shareType = shareType;
        return this;
    }
    public String getShareType() {
        return this.shareType;
    }

}
