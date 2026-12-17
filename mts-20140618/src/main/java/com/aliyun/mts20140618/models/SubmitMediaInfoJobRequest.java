// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class SubmitMediaInfoJobRequest extends TeaModel {
    /**
     * <p>Specifies whether to submit an asynchronous job. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: submits an asynchronous job. This value is recommended.</li>
     * <li><strong>false</strong>: does not submit an asynchronous job.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Async")
    public Boolean async;

    /**
     * <p>The additional configuration for media information analysis, which is a JSON string. Currently, only the needMd5 field (Boolean) is supported. This field specifies whether to calculate and return the MD5 hash value of the input media file. This field takes effect only for asynchronous jobs (when Async is set to <strong>true</strong>). If this field is not configured, the MD5 hash value is not calculated.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;needMd5&quot;:true}</p>
     */
    @NameInMap("Config")
    public String config;

    /**
     * <p>The job input. For more information, see <a href="~~29253#section-f3p-d24-y2b~~">Input details</a>.</p>
     * <blockquote>
     * <ul>
     * <li>In ApsaraVideo Media Processing API operations, the Object parameter must be <a href="https://help.aliyun.com/document_detail/423796.html">URL-encoded</a> based on UTF-8 before use.</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>The region of the OSS bucket must be the same as the region where MPS is deployed.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Bucket&quot;:&quot;example-bucket&quot;,&quot;Location&quot;:&quot;example-location&quot;,&quot;Object&quot;:&quot;example%2Fexample.flv&quot;}</p>
     */
    @NameInMap("Input")
    public String input;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The ID of the MPS queue. For more information, see <a href="https://help.aliyun.com/document_detail/29197.html">Terms</a>.</p>
     * <ul>
     * <li>Valid values: You can query and create MPS queues in the <a href="https://mps.console.aliyun.com/overview">MPS console</a> by choosing <strong>Global Settings</strong> &gt; <strong>MPS Queues</strong>.</li>
     * <li>If you need asynchronous notifications, attach an MNS message to the MPS queue. For more information, see &lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/42618.html">Accept message notifications</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/en/mps/receive-message-notifications/?spm=a2c63.p38356.0.0.b48576d2jxNSca">Accept message notifications</a>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>88c6ca184c0e432bbf5b665e2a15****</p>
     */
    @NameInMap("PipelineId")
    public String pipelineId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The custom user data. It can contain letters, digits, and hyphens (-), and cannot start with a special character. The maximum length is 1,024 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>testid-001</p>
     */
    @NameInMap("UserData")
    public String userData;

    public static SubmitMediaInfoJobRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitMediaInfoJobRequest self = new SubmitMediaInfoJobRequest();
        return TeaModel.build(map, self);
    }

    public SubmitMediaInfoJobRequest setAsync(Boolean async) {
        this.async = async;
        return this;
    }
    public Boolean getAsync() {
        return this.async;
    }

    public SubmitMediaInfoJobRequest setConfig(String config) {
        this.config = config;
        return this;
    }
    public String getConfig() {
        return this.config;
    }

    public SubmitMediaInfoJobRequest setInput(String input) {
        this.input = input;
        return this;
    }
    public String getInput() {
        return this.input;
    }

    public SubmitMediaInfoJobRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public SubmitMediaInfoJobRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public SubmitMediaInfoJobRequest setPipelineId(String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }
    public String getPipelineId() {
        return this.pipelineId;
    }

    public SubmitMediaInfoJobRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public SubmitMediaInfoJobRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public SubmitMediaInfoJobRequest setUserData(String userData) {
        this.userData = userData;
        return this;
    }
    public String getUserData() {
        return this.userData;
    }

}
