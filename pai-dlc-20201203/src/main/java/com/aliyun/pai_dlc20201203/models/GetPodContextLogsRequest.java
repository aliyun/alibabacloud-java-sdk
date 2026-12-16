// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetPodContextLogsRequest extends TeaModel {
    /**
     * <p>The number of preceding log entries to retrieve. Default value: 25. The value must be in the range of [0, 100).</p>
     * 
     * <strong>example:</strong>
     * <p>25</p>
     */
    @NameInMap("BackLines")
    public Integer backLines;

    /**
     * <p>The number of subsequent log entries to retrieve. Default value: 100. The value must be in the range of [0, 100).</p>
     * 
     * <strong>example:</strong>
     * <p>25</p>
     */
    @NameInMap("ForwardLines")
    public Integer forwardLines;

    /**
     * <p>The ID of the log entry.</p>
     * 
     * <strong>example:</strong>
     * <p>4|xxxxxx|x|x%xxxxxx-x</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The parameter used to determine whether to truncate logs. If IgnoreTruncate is set to false, single log entries longer than a certain threshold in the returned logs are truncated. If IgnoreTruncate is set to true, none of the returned logs are truncated, but the logs may be returned early.</p>
     */
    @NameInMap("IgnoreTruncate")
    public Boolean ignoreTruncate;

    /**
     * <p>The temporary token used for authentication.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9*****</p>
     */
    @NameInMap("Token")
    public String token;

    public static GetPodContextLogsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetPodContextLogsRequest self = new GetPodContextLogsRequest();
        return TeaModel.build(map, self);
    }

    public GetPodContextLogsRequest setBackLines(Integer backLines) {
        this.backLines = backLines;
        return this;
    }
    public Integer getBackLines() {
        return this.backLines;
    }

    public GetPodContextLogsRequest setForwardLines(Integer forwardLines) {
        this.forwardLines = forwardLines;
        return this;
    }
    public Integer getForwardLines() {
        return this.forwardLines;
    }

    public GetPodContextLogsRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public GetPodContextLogsRequest setIgnoreTruncate(Boolean ignoreTruncate) {
        this.ignoreTruncate = ignoreTruncate;
        return this;
    }
    public Boolean getIgnoreTruncate() {
        return this.ignoreTruncate;
    }

    public GetPodContextLogsRequest setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

}
