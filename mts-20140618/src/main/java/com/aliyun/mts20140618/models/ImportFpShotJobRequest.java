// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class ImportFpShotJobRequest extends TeaModel {
    /**
     * <p>The ID of the DNA library. It is used to import text features in batches. A library can process only one import job in parallel. You can obtain the ID from the response parameters of <a href="https://help.aliyun.com/document_detail/170149.html">Submit a DNA library creation job</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>88c6ca184c0e47098a5b665e2a12****</p>
     */
    @NameInMap("FpDBId")
    public String fpDBId;

    /**
     * <p>The import configuration. The value is a JSON object. Example: <code>{&quot;SaveType&quot;:&quot;onlysave&quot;}</code>. The <code>SaveType</code> field specifies the storage type. Valid values:</p>
     * <ul>
     * <li><p><strong>save</strong>: Deduplicates and imports data.</p>
     * </li>
     * <li><p><strong>onlysave</strong>: Imports data without deduplication.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;SaveType&quot;:&quot;onlysave&quot;}</p>
     */
    @NameInMap("FpImportConfig")
    public String fpImportConfig;

    /**
     * <p>The OSS address of the import file. The value is a JSON object. Example: <code>{&quot;Bucket&quot;:&quot;example-bucket&quot;,&quot;Location&quot;:&quot;oss-cn-shanghai&quot;,&quot;Object&quot;:&quot;example.txt&quot;}</code>.</p>
     * <blockquote>
     * <p>The region of the OSS bucket must be the same as the region where ApsaraVideo Media Processing (MPS) is deployed.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Bucket&quot;:&quot;example-bucket&quot;,&quot;Location&quot;:&quot;oss-cn-shanghai&quot;,&quot;Object&quot;:&quot;example.txt&quot;}</p>
     */
    @NameInMap("Input")
    public String input;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The ID of the MPS queue. You can obtain the ID from the <strong>MPS console</strong> &gt; <strong>Global Settings</strong> &gt; <strong>MPS Queues</strong> page. It is used to distinguish business and bind message notifications. If this parameter is not specified, the default MPS queue is used and no message notification is bound.</p>
     * 
     * <strong>example:</strong>
     * <p>ae687c02fe944327ba9631e50da2****</p>
     */
    @NameInMap("PipelineId")
    public String pipelineId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The custom user data. It supports Chinese characters, English letters, digits, and special characters. The maximum length is 128 bytes.</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static ImportFpShotJobRequest build(java.util.Map<String, ?> map) throws Exception {
        ImportFpShotJobRequest self = new ImportFpShotJobRequest();
        return TeaModel.build(map, self);
    }

    public ImportFpShotJobRequest setFpDBId(String fpDBId) {
        this.fpDBId = fpDBId;
        return this;
    }
    public String getFpDBId() {
        return this.fpDBId;
    }

    public ImportFpShotJobRequest setFpImportConfig(String fpImportConfig) {
        this.fpImportConfig = fpImportConfig;
        return this;
    }
    public String getFpImportConfig() {
        return this.fpImportConfig;
    }

    public ImportFpShotJobRequest setInput(String input) {
        this.input = input;
        return this;
    }
    public String getInput() {
        return this.input;
    }

    public ImportFpShotJobRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public ImportFpShotJobRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ImportFpShotJobRequest setPipelineId(String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }
    public String getPipelineId() {
        return this.pipelineId;
    }

    public ImportFpShotJobRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ImportFpShotJobRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public ImportFpShotJobRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
