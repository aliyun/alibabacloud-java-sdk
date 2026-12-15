// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class LogItem extends TeaModel {
    /**
     * <p>The list of log fields.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Contents")
    public java.util.List<LogContent> contents;

    /**
     * <p>The log time in UNIX timestamp format, representing the number of seconds elapsed since 00:00:00 UTC on January 1, 1970.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1690254376</p>
     */
    @NameInMap("Time")
    public Integer time;

    /**
     * <p>The nanosecond part of the log time. Valid values: 0 to 999999999.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789</p>
     */
    @NameInMap("TimeNs")
    public Integer timeNs;

    public static LogItem build(java.util.Map<String, ?> map) throws Exception {
        LogItem self = new LogItem();
        return TeaModel.build(map, self);
    }

    public LogItem setContents(java.util.List<LogContent> contents) {
        this.contents = contents;
        return this;
    }
    public java.util.List<LogContent> getContents() {
        return this.contents;
    }

    public LogItem setTime(Integer time) {
        this.time = time;
        return this;
    }
    public Integer getTime() {
        return this.time;
    }

    public LogItem setTimeNs(Integer timeNs) {
        this.timeNs = timeNs;
        return this;
    }
    public Integer getTimeNs() {
        return this.timeNs;
    }

}
