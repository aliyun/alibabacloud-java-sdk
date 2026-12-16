// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class BatchUndeployHttpApiRoutesRequest extends TeaModel {
    /**
     * <p>Specifies whether to undeploy the routes asynchronously. Default value: true. If this parameter is set to true, the acceptance result of the current request is returned. If this parameter is set to false, the system waits until the batch processing is complete.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("async")
    public Boolean async;

    /**
     * <p>The list of route IDs to be undeployed. You can query the IDs by calling ListHttpApiRoutes. If undeployAll is false or not specified, you must specify at least one route ID that belongs to the HTTP API. Duplicate IDs are processed only once.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;hr-cr82undlhtgr01****&quot;,&quot;hr-cr82undlhtgr02****&quot;]</p>
     */
    @NameInMap("routeIds")
    public java.util.List<String> routeIds;

    /**
     * <p>Specifies whether to undeploy all routes under the HTTP API. Default value: false. If this parameter is set to false, routes are selected based on routeIds. If this parameter is set to true, all routes are processed even if routeIds is specified.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("undeployAll")
    public Boolean undeployAll;

    public static BatchUndeployHttpApiRoutesRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchUndeployHttpApiRoutesRequest self = new BatchUndeployHttpApiRoutesRequest();
        return TeaModel.build(map, self);
    }

    public BatchUndeployHttpApiRoutesRequest setAsync(Boolean async) {
        this.async = async;
        return this;
    }
    public Boolean getAsync() {
        return this.async;
    }

    public BatchUndeployHttpApiRoutesRequest setRouteIds(java.util.List<String> routeIds) {
        this.routeIds = routeIds;
        return this;
    }
    public java.util.List<String> getRouteIds() {
        return this.routeIds;
    }

    public BatchUndeployHttpApiRoutesRequest setUndeployAll(Boolean undeployAll) {
        this.undeployAll = undeployAll;
        return this;
    }
    public Boolean getUndeployAll() {
        return this.undeployAll;
    }

}
