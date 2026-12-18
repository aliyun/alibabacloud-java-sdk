// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class HttpRouteSystemParameterMapping extends TeaModel {
    /**
     * <p>If omitted or empty, APIID, APIName, RouteId, RouteName, ConsumerID, ConsumerName, and ConsumerExtInfo use x-apig-api-id, x-apig-api-name, x-apig-route-id, x-apig-route-name, x-apig-consumer-id, x-apig-consumer-name, and x-apig-consumer-ext-info, respectively. Header and query parameters share the default names. The header cannot be Host, a pseudo-header, X-Mse-Consumer, or X-Mse-Consumer-Id.</p>
     * 
     * <strong>example:</strong>
     * <p>x-apig-route-name</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>APIID and APIName use the published ID and name of the HTTP API to which the matched route belongs. RouteId and RouteName use the resource ID and published logical name of the route. ConsumerID, ConsumerName, and ConsumerExtInfo use the ID, name, and extended information of the successfully authenticated consumer. If the source value is empty, the original request value is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>RouteName</p>
     */
    @NameInMap("source")
    public String source;

    public static HttpRouteSystemParameterMapping build(java.util.Map<String, ?> map) throws Exception {
        HttpRouteSystemParameterMapping self = new HttpRouteSystemParameterMapping();
        return TeaModel.build(map, self);
    }

    public HttpRouteSystemParameterMapping setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public HttpRouteSystemParameterMapping setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

}
