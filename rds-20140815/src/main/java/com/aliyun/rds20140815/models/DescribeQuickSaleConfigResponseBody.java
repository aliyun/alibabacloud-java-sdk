// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rds20140815.models;

import com.aliyun.tea.*;

public class DescribeQuickSaleConfigResponseBody extends TeaModel {
    /**
     * <p>The commodity code. Valid values:</p>
     * <ul>
     * <li><p>rds: subscription</p>
     * </li>
     * <li><p>bards: pay-as-you-go</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>rds</p>
     */
    @NameInMap("Commodity")
    public String commodity;

    /**
     * <p>The commodity configuration details.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;cn-hangzhou&quot;:{&quot;MySQL&quot;:{&quot;8.0&quot;:{&quot;Basic&quot;:{&quot;cloud_essd0&quot;:[{&quot;engineVersion&quot;:&quot;8.0&quot;,&quot;commodity&quot;:&quot;rds&quot;,&quot;specification&quot;:[{&quot;classBlock&quot;:{&quot;standards&quot;:&quot;General-purpose&quot;,&quot;classCode&quot;:&quot;mysql.n2e.medium.1&quot;,&quot;description&quot;:&quot;2 vCPUs, 4GB RAM&quot;},&quot;storageBlock&quot;:{&quot;min&quot;:&quot;20&quot;,&quot;max&quot;:&quot;30000&quot;,&quot;step&quot;:&quot;5&quot;},&quot;zoneIdList&quot;:&quot;cn-hangzhou-j,cn-hangzhou-e,cn-hangzhou-k&quot;}],&quot;nodeType&quot;:&quot;Basic&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;engine&quot;:&quot;MySQL&quot;,&quot;storageType&quot;:&quot;cloud_essd0&quot;}]}}}}}</p>
     */
    @NameInMap("Items")
    public java.util.Map<String, ?> items;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>5DFFE9EC-3369-5937-A4E2-507C0C86A4C6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DescribeQuickSaleConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeQuickSaleConfigResponseBody self = new DescribeQuickSaleConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeQuickSaleConfigResponseBody setCommodity(String commodity) {
        this.commodity = commodity;
        return this;
    }
    public String getCommodity() {
        return this.commodity;
    }

    public DescribeQuickSaleConfigResponseBody setItems(java.util.Map<String, ?> items) {
        this.items = items;
        return this;
    }
    public java.util.Map<String, ?> getItems() {
        return this.items;
    }

    public DescribeQuickSaleConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}
