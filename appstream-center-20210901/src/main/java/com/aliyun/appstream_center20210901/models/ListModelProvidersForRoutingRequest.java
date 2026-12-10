// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class ListModelProvidersForRoutingRequest extends TeaModel {
    /**
     * <p>The routing scenario. This parameter is case-sensitive. Valid values: Chat and VideoGeneration.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>VideoGeneration</p>
     */
    @NameInMap("RoutingScene")
    public String routingScene;

    public static ListModelProvidersForRoutingRequest build(java.util.Map<String, ?> map) throws Exception {
        ListModelProvidersForRoutingRequest self = new ListModelProvidersForRoutingRequest();
        return TeaModel.build(map, self);
    }

    public ListModelProvidersForRoutingRequest setRoutingScene(String routingScene) {
        this.routingScene = routingScene;
        return this;
    }
    public String getRoutingScene() {
        return this.routingScene;
    }

}
