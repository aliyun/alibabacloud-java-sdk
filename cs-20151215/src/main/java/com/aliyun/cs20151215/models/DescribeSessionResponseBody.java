// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class DescribeSessionResponseBody extends TeaModel {
    /**
     * <p>The session summary. The content varies depending on the session source and may be empty if no summary is generated.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;title&quot;:&quot;Query cluster status&quot;}</p>
     */
    @NameInMap("abstract")
    public java.util.Map<String, ?> _abstract;

    /**
     * <p>The context provided when the session is created, such as the cluster ID. The specific fields depend on the session scenario and may be empty if not provided.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;cluster_id&quot;:&quot;c0123456789abcdef0123456789abcdef&quot;}</p>
     */
    @NameInMap("context")
    public java.util.Map<String, ?> context;

    /**
     * <p>The time when the session was created, in RFC 3339 format and UTC time zone.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-04-22T05:56:09Z</p>
     */
    @NameInMap("create_time")
    public String createTime;

    /**
     * <p>The session mode. agent indicates agent mode, and chat indicates conversation mode.</p>
     * 
     * <strong>example:</strong>
     * <p>agent</p>
     */
    @NameInMap("mode")
    public String mode;

    /**
     * <p>The session ID, which is the same as the SessionID in the request.</p>
     * 
     * <strong>example:</strong>
     * <p>3ab93bc4c0f842f18f12db2ea11cbfa7</p>
     */
    @NameInMap("session_id")
    public String sessionId;

    /**
     * <p>The session source, which may be empty. To confirm the source, call ListSessions and check the source field of the corresponding session.</p>
     * 
     * <strong>example:</strong>
     * <p>user</p>
     */
    @NameInMap("source")
    public String source;

    /**
     * <p>The session title.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;Help me diagnose the cluster&quot;</p>
     */
    @NameInMap("title")
    public String title;

    /**
     * <p>The time when the session was last updated, in RFC 3339 format and UTC time zone.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-04-22T05:56:09Z</p>
     */
    @NameInMap("update_time")
    public String updateTime;

    public static DescribeSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSessionResponseBody self = new DescribeSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSessionResponseBody set_abstract(java.util.Map<String, ?> _abstract) {
        this._abstract = _abstract;
        return this;
    }
    public java.util.Map<String, ?> get_abstract() {
        return this._abstract;
    }

    public DescribeSessionResponseBody setContext(java.util.Map<String, ?> context) {
        this.context = context;
        return this;
    }
    public java.util.Map<String, ?> getContext() {
        return this.context;
    }

    public DescribeSessionResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public DescribeSessionResponseBody setMode(String mode) {
        this.mode = mode;
        return this;
    }
    public String getMode() {
        return this.mode;
    }

    public DescribeSessionResponseBody setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public DescribeSessionResponseBody setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public DescribeSessionResponseBody setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public DescribeSessionResponseBody setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

}
