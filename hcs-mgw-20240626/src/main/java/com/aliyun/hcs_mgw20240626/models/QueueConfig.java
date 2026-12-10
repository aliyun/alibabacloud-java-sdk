// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hcs_mgw20240626.models;

import com.aliyun.tea.*;

public class QueueConfig extends TeaModel {
    /**
     * <p>The access key for the message queue.</p>
     * 
     * <strong>example:</strong>
     * <p>ak******</p>
     */
    @NameInMap("QueueAccessId")
    public String queueAccessId;

    /**
     * <p>The access key for the message queue.</p>
     * 
     * <strong>example:</strong>
     * <p>sk******</p>
     */
    @NameInMap("QueueAccessKey")
    public String queueAccessKey;

    /**
     * <p>The access domain name of the message queue.</p>
     */
    @NameInMap("QueueDomain")
    public String queueDomain;

    /**
     * <p>The name of the message queue.</p>
     * 
     * <strong>example:</strong>
     * <p>aws-sqs</p>
     */
    @NameInMap("QueueName")
    public String queueName;

    /**
     * <p>The region where the message queue is located.</p>
     * 
     * <strong>example:</strong>
     * <p>ap-southeast-1</p>
     */
    @NameInMap("QueueRegion")
    public String queueRegion;

    /**
     * <p>The message queue type. The value is aws_sqs for an S3 source and aliyun_smq for an OSS source.</p>
     * 
     * <strong>example:</strong>
     * <p>aws_sqs</p>
     */
    @NameInMap("QueueType")
    public String queueType;

    public static QueueConfig build(java.util.Map<String, ?> map) throws Exception {
        QueueConfig self = new QueueConfig();
        return TeaModel.build(map, self);
    }

    public QueueConfig setQueueAccessId(String queueAccessId) {
        this.queueAccessId = queueAccessId;
        return this;
    }
    public String getQueueAccessId() {
        return this.queueAccessId;
    }

    public QueueConfig setQueueAccessKey(String queueAccessKey) {
        this.queueAccessKey = queueAccessKey;
        return this;
    }
    public String getQueueAccessKey() {
        return this.queueAccessKey;
    }

    public QueueConfig setQueueDomain(String queueDomain) {
        this.queueDomain = queueDomain;
        return this;
    }
    public String getQueueDomain() {
        return this.queueDomain;
    }

    public QueueConfig setQueueName(String queueName) {
        this.queueName = queueName;
        return this;
    }
    public String getQueueName() {
        return this.queueName;
    }

    public QueueConfig setQueueRegion(String queueRegion) {
        this.queueRegion = queueRegion;
        return this;
    }
    public String getQueueRegion() {
        return this.queueRegion;
    }

    public QueueConfig setQueueType(String queueType) {
        this.queueType = queueType;
        return this;
    }
    public String getQueueType() {
        return this.queueType;
    }

}
