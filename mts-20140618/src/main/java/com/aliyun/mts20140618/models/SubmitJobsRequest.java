// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mts20140618.models;

import com.aliyun.tea.*;

public class SubmitJobsRequest extends TeaModel {
    /**
     * <p>The job input. For more information, see <a href="https://help.aliyun.com/document_detail/29253.html">Input details</a>.</p>
     * <blockquote>
     * <ul>
     * <li>In ApsaraVideo Media Processing (MPS) API operations, an object must be URL-encoded in UTF-8 before it is used.</li>
     * </ul>
     * </blockquote>
     * <ul>
     * <li>The region of the OSS bucket must be the same as the region where MPS is deployed.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Bucket&quot;:&quot;exampleBucket&quot;,&quot;Location&quot;:&quot;oss-cn-hangzhou&quot;,&quot;Object&quot;:&quot;example.flv&quot;,&quot;Referer&quot;: &quot;OSS anti-theft chain parameters set by the user in the OSS console&quot;}</p>
     */
    @NameInMap("Input")
    public String input;

    /**
     * <p>The OSS bucket where the output file is stored.</p>
     * <ul>
     * <li>The bucket must comply with OSS bucket definitions. For more information, see <a href="https://help.aliyun.com/document_detail/31827.html">Terms</a>.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>exampleBucket</p>
     */
    @NameInMap("OutputBucket")
    public String outputBucket;

    /**
     * <p>The region (OSS region) of the OSS bucket where the output file is stored.</p>
     * <ul>
     * <li>The OSS bucket must be in the same region as ApsaraVideo Media Processing.</li>
     * <li>The bucket must comply with OSS bucket definitions. For more information, see <a href="https://help.aliyun.com/document_detail/31827.html">Terms</a>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>oss-cn-hangzhou</p>
     */
    @NameInMap("OutputLocation")
    public String outputLocation;

    /**
     * <p>The job output configurations. For more information, see <a href="https://help.aliyun.com/document_detail/29253.html">Output details</a>.</p>
     * <ul>
     * <li>Outputs is a JSON array of Output objects. The maximum size is 30.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;OutputObject&quot;:&quot;exampleOutput.mp4&quot;,&quot;TemplateId&quot;:&quot;6181666213ab41b9bc21da8ff5ff****&quot;,&quot;WaterMarks&quot;:[{&quot;InputFile&quot;:{&quot;Bucket&quot;:&quot;exampleBucket&quot;,&quot;Location&quot;:&quot;oss-cn-hangzhou&quot;,&quot;Object&quot;:&quot;image_01.png&quot;},&quot;WaterMarkTemplateId&quot;:&quot;9b772ce2740d4d55876d8b542d47****&quot;}],&quot;UserData&quot;:&quot;testid-001&quot;}]</p>
     */
    @NameInMap("Outputs")
    public String outputs;

    @NameInMap("OwnerAccount")
    public String ownerAccount;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The ApsaraVideo Media Processing (MPS) queue ID. For more information, see <a href="https://help.aliyun.com/document_detail/31827.html">Terms</a>.</p>
     * <ul>
     * <li><p>You can view the ID in the <a href="https://mps.console.aliyun.com/overview">MPS console</a> by choosing <strong>Global Settings</strong> &gt; <strong>MPS queues and callbacks</strong>.</p>
     * </li>
     * <li><p>If you need asynchronous notifications, attach a Message Service (MNS) message to the MPS queue. For more information, see &lt;props=&quot;china&quot;&gt;<a href="https://help.aliyun.com/document_detail/42618.html">Receive message notifications</a>&lt;props=&quot;intl&quot;&gt;<a href="https://www.alibabacloud.com/help/zh/apsaravideo-for-media-processing/latest/receive-message-notifications">Receive message notifications</a>.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dd3dae411e704030b921e52698e5****</p>
     */
    @NameInMap("PipelineId")
    public String pipelineId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static SubmitJobsRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitJobsRequest self = new SubmitJobsRequest();
        return TeaModel.build(map, self);
    }

    public SubmitJobsRequest setInput(String input) {
        this.input = input;
        return this;
    }
    public String getInput() {
        return this.input;
    }

    public SubmitJobsRequest setOutputBucket(String outputBucket) {
        this.outputBucket = outputBucket;
        return this;
    }
    public String getOutputBucket() {
        return this.outputBucket;
    }

    public SubmitJobsRequest setOutputLocation(String outputLocation) {
        this.outputLocation = outputLocation;
        return this;
    }
    public String getOutputLocation() {
        return this.outputLocation;
    }

    public SubmitJobsRequest setOutputs(String outputs) {
        this.outputs = outputs;
        return this;
    }
    public String getOutputs() {
        return this.outputs;
    }

    public SubmitJobsRequest setOwnerAccount(String ownerAccount) {
        this.ownerAccount = ownerAccount;
        return this;
    }
    public String getOwnerAccount() {
        return this.ownerAccount;
    }

    public SubmitJobsRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public SubmitJobsRequest setPipelineId(String pipelineId) {
        this.pipelineId = pipelineId;
        return this;
    }
    public String getPipelineId() {
        return this.pipelineId;
    }

    public SubmitJobsRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public SubmitJobsRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}
