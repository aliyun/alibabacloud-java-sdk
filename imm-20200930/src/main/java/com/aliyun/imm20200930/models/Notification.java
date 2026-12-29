// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.imm20200930.models;

import com.aliyun.tea.*;

public class Notification extends TeaModel {
    /**
     * <p>Uses an OSS file to receive task notifications. After you provide the file URL, detailed task execution information is written to the file in JSON format. In most cases, you only need to receive message notifications through <a href="https://help.aliyun.com/document_detail/161886.html">EventBridge</a>, <a href="https://help.aliyun.com/document_detail/27412.html">MNS</a>, or <a href="https://help.aliyun.com/document_detail/29530.html">RocketMQ</a>. However, if the task execution information is large, such as in compressed file preview or decompression tasks, you can provide this file URL to obtain the specific task execution results.</p>
     * <p>The OSS URL format is oss://${Bucket}/${Object}. <code>${Bucket}</code> is the name of the OSS bucket that resides in the same region as the current project. <code>${Object}</code> is the full path of the file, including the file name extension.</p>
     * <blockquote>
     * <p>Notice: This file is not used as a message notification method. It serves only as a container for receiving detailed task execution information. Task status information is sent through message notifications. This file contains only the detailed task execution information.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>oss://test-bucket/test-object.json</p>
     */
    @NameInMap("ExtendedMessageURI")
    public String extendedMessageURI;

    /**
     * <p>The MNS notification parameter object.</p>
     */
    @NameInMap("MNS")
    public MNS MNS;

    /**
     * <p>The RocketMQ notification parameter object.</p>
     */
    @NameInMap("RocketMQ")
    public RocketMQ rocketMQ;

    public static Notification build(java.util.Map<String, ?> map) throws Exception {
        Notification self = new Notification();
        return TeaModel.build(map, self);
    }

    public Notification setExtendedMessageURI(String extendedMessageURI) {
        this.extendedMessageURI = extendedMessageURI;
        return this;
    }
    public String getExtendedMessageURI() {
        return this.extendedMessageURI;
    }

    public Notification setMNS(MNS MNS) {
        this.MNS = MNS;
        return this;
    }
    public MNS getMNS() {
        return this.MNS;
    }

    public Notification setRocketMQ(RocketMQ rocketMQ) {
        this.rocketMQ = rocketMQ;
        return this;
    }
    public RocketMQ getRocketMQ() {
        return this.rocketMQ;
    }

}
