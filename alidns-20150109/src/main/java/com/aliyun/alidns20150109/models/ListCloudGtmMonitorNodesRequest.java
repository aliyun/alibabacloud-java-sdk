// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class ListCloudGtmMonitorNodesRequest extends TeaModel {
    /**
     * <p>The language of the response. Valid values:</p>
     * <ul>
     * <li><p><strong>zh-CN</strong>: Chinese.</p>
     * </li>
     * <li><p><strong>en-US</strong> (default): English.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("AcceptLanguage")
    public String acceptLanguage;

    /**
     * <p>Specifies whether the result list includes disabled nodes.</p>
     */
    @NameInMap("ShowDisabledNodes")
    public Boolean showDisabledNodes;

    public static ListCloudGtmMonitorNodesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCloudGtmMonitorNodesRequest self = new ListCloudGtmMonitorNodesRequest();
        return TeaModel.build(map, self);
    }

    public ListCloudGtmMonitorNodesRequest setAcceptLanguage(String acceptLanguage) {
        this.acceptLanguage = acceptLanguage;
        return this;
    }
    public String getAcceptLanguage() {
        return this.acceptLanguage;
    }

    public ListCloudGtmMonitorNodesRequest setShowDisabledNodes(Boolean showDisabledNodes) {
        this.showDisabledNodes = showDisabledNodes;
        return this;
    }
    public Boolean getShowDisabledNodes() {
        return this.showDisabledNodes;
    }

}
