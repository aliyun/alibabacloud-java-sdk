// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetPodContextEventsRequest extends TeaModel {
    /**
     * <p>The number of context events to retrieve before the event.</p>
     * 
     * <strong>example:</strong>
     * <p>25</p>
     */
    @NameInMap("BackLines")
    public Integer backLines;

    /**
     * <p>The number of context events to retrieve after the event.</p>
     * 
     * <strong>example:</strong>
     * <p>25</p>
     */
    @NameInMap("ForwardLines")
    public Integer forwardLines;

    /**
     * <p>The ID of the event, which is used to retrieve the related context.</p>
     * 
     * <strong>example:</strong>
     * <p>event-example-001</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The temporary token used for authentication.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9*****</p>
     */
    @NameInMap("Token")
    public String token;

    public static GetPodContextEventsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetPodContextEventsRequest self = new GetPodContextEventsRequest();
        return TeaModel.build(map, self);
    }

    public GetPodContextEventsRequest setBackLines(Integer backLines) {
        this.backLines = backLines;
        return this;
    }
    public Integer getBackLines() {
        return this.backLines;
    }

    public GetPodContextEventsRequest setForwardLines(Integer forwardLines) {
        this.forwardLines = forwardLines;
        return this;
    }
    public Integer getForwardLines() {
        return this.forwardLines;
    }

    public GetPodContextEventsRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public GetPodContextEventsRequest setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

}
