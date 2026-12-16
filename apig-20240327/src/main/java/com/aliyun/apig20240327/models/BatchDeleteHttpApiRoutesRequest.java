// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class BatchDeleteHttpApiRoutesRequest extends TeaModel {
    /**
     * <p>Specifies whether to delete all routes under the HTTP API. Default value: false. If this parameter is set to false, routes are selected based on routeIds. If this parameter is set to true, all routes are processed even if routeIds is specified.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("deleteAll")
    public Boolean deleteAll;

    /**
     * <p>The list of IDs of the routes to be deleted. You can query the IDs by calling ListHttpApiRoutes. If deleteAll is set to false or not specified, you must specify at least one route ID that belongs to the HTTP API. Duplicate IDs are processed only once.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;hr-cr82undlhtgr01****&quot;,&quot;hr-cr82undlhtgr02****&quot;]</p>
     */
    @NameInMap("routeIds")
    public java.util.List<String> routeIds;

    public static BatchDeleteHttpApiRoutesRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchDeleteHttpApiRoutesRequest self = new BatchDeleteHttpApiRoutesRequest();
        return TeaModel.build(map, self);
    }

    public BatchDeleteHttpApiRoutesRequest setDeleteAll(Boolean deleteAll) {
        this.deleteAll = deleteAll;
        return this;
    }
    public Boolean getDeleteAll() {
        return this.deleteAll;
    }

    public BatchDeleteHttpApiRoutesRequest setRouteIds(java.util.List<String> routeIds) {
        this.routeIds = routeIds;
        return this;
    }
    public java.util.List<String> getRouteIds() {
        return this.routeIds;
    }

}
