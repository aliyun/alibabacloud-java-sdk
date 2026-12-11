// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class GetSnapshotErrorFileDownloadLinkRequest extends TeaModel {
    /**
     * <p>The ID of the backup client. Optional.</p>
     * 
     * <strong>example:</strong>
     * <p>c-000***o48</p>
     */
    @NameInMap("ClientId")
    public String clientId;

    /**
     * <p>The file that records backup failure information, including information about partially completed backups. Set the value to the ErrorFile field returned by operations such as ListSnapshots. The value is typically the backup job ID with a .csv suffix. Temporary report files that start with temp/ are also supported.</p>
     * 
     * <strong>example:</strong>
     * <p>job-000***gb6_0.csv</p>
     */
    @NameInMap("ErrorFile")
    public String errorFile;

    /**
     * <p><strong>[Deprecated]</strong> Do not specify this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>Deprecated</p>
     */
    @NameInMap("Token")
    public String token;

    /**
     * <p>The ID of the backup vault. Optional.</p>
     * 
     * <strong>example:</strong>
     * <p>v-000***jtz</p>
     */
    @NameInMap("VaultId")
    public String vaultId;

    public static GetSnapshotErrorFileDownloadLinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSnapshotErrorFileDownloadLinkRequest self = new GetSnapshotErrorFileDownloadLinkRequest();
        return TeaModel.build(map, self);
    }

    public GetSnapshotErrorFileDownloadLinkRequest setClientId(String clientId) {
        this.clientId = clientId;
        return this;
    }
    public String getClientId() {
        return this.clientId;
    }

    public GetSnapshotErrorFileDownloadLinkRequest setErrorFile(String errorFile) {
        this.errorFile = errorFile;
        return this;
    }
    public String getErrorFile() {
        return this.errorFile;
    }

    public GetSnapshotErrorFileDownloadLinkRequest setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

    public GetSnapshotErrorFileDownloadLinkRequest setVaultId(String vaultId) {
        this.vaultId = vaultId;
        return this;
    }
    public String getVaultId() {
        return this.vaultId;
    }

}
