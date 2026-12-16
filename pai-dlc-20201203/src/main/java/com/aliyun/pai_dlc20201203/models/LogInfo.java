// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class LogInfo extends TeaModel {
    /**
     * <p>The text content of the log.</p>
     * 
     * <strong>example:</strong>
     * <p>Network is under initialization...</p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The ID of the log, which is used to retrieve the related context.</p>
     * 
     * <strong>example:</strong>
     * <p>4|xxxxxx|x|x%xxxxxx-x</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>Indicates whether the log is truncated. A value of true indicates that the log is truncated. A value of false indicates that the log is not truncated.</p>
     */
    @NameInMap("IsTruncated")
    public Boolean isTruncated;

    /**
     * <p>The ID of the pod to which the log belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>dlcxxxxx-master-0</p>
     */
    @NameInMap("PodId")
    public String podId;

    /**
     * <p>The UID of the pod to which the log belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>94a7cc7c-xxxx-xxxxx-xxxx-xxxxxx</p>
     */
    @NameInMap("PodUid")
    public String podUid;

    /**
     * <p>The source of the log.</p>
     * 
     * <strong>example:</strong>
     * <p>stderr</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The timestamp of the log in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-11-21T02:59:42Z</p>
     */
    @NameInMap("Time")
    public String time;

    public static LogInfo build(java.util.Map<String, ?> map) throws Exception {
        LogInfo self = new LogInfo();
        return TeaModel.build(map, self);
    }

    public LogInfo setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public LogInfo setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public LogInfo setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }
    public Boolean getIsTruncated() {
        return this.isTruncated;
    }

    public LogInfo setPodId(String podId) {
        this.podId = podId;
        return this;
    }
    public String getPodId() {
        return this.podId;
    }

    public LogInfo setPodUid(String podUid) {
        this.podUid = podUid;
        return this;
    }
    public String getPodUid() {
        return this.podUid;
    }

    public LogInfo setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public LogInfo setTime(String time) {
        this.time = time;
        return this;
    }
    public String getTime() {
        return this.time;
    }

}
