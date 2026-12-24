// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class PutIncidentCommandRequest extends TeaModel {
    /**
     * <p>The event command passed as a JSON string. The <code>command</code> field specifies the operation to execute. For example, <code>CLAIM</code> indicates claiming an event. Other fields depend on the selected command. When constructing an HTTP query string directly, URL-encode this value.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;command&quot;:&quot;CLAIM&quot;}</p>
     */
    @NameInMap("commandContent")
    public String commandContent;

    /**
     * <p>The session JWT of the event handling page. This value is obtained from the <code>sessionId</code> parameter in the page URL and is used to identify the calling user and the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>[REDACTED JWT]</p>
     */
    @NameInMap("session")
    public String session;

    /**
     * <p>The operation JWT used for event handling. When executing regular event commands, use an unexpired token that is issued after logon and matches the current calling identity.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>[REDACTED JWT]</p>
     */
    @NameInMap("token")
    public String token;

    /**
     * <p>The CloudMonitor workspace ID. When calling this operation from the console, pass the ID of the workspace to which the target event belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-1234567890123456-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static PutIncidentCommandRequest build(java.util.Map<String, ?> map) throws Exception {
        PutIncidentCommandRequest self = new PutIncidentCommandRequest();
        return TeaModel.build(map, self);
    }

    public PutIncidentCommandRequest setCommandContent(String commandContent) {
        this.commandContent = commandContent;
        return this;
    }
    public String getCommandContent() {
        return this.commandContent;
    }

    public PutIncidentCommandRequest setSession(String session) {
        this.session = session;
        return this;
    }
    public String getSession() {
        return this.session;
    }

    public PutIncidentCommandRequest setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

    public PutIncidentCommandRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}
