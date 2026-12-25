// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CreateInventoryJobRequest extends TeaModel {
    /**
     * <p>The JSON string of the inventory parameters.</p>
     * <table>
     * <thead>
     * <tr>
     * <th>Parameter</th>
     * <th>Type</th>
     * <th>Required</th>
     * <th>Description</th>
     * </tr>
     * </thead>
     * <tbody><tr>
     * <td><code>instanceIds</code></td>
     * <td><code>List&lt;Integer&gt;</code></td>
     * <td>No</td>
     * <td>The list of instance IDs selected for the inventory.</td>
     * </tr>
     * <tr>
     * <td><code>dbIds</code></td>
     * <td><code>List&lt;Integer&gt;</code></td>
     * <td>No</td>
     * <td>The list of database IDs selected for the inventory.</td>
     * </tr>
     * <tr>
     * <td><code>tableIds</code></td>
     * <td><code>Map&lt;Integer, List&lt;String&gt;&gt;</code></td>
     * <td>No</td>
     * <td>The list of tables selected for the inventory. The key is the database ID, and the value is the list of table names in the database.</td>
     * </tr>
     * </tbody></table>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;instanceIds&quot;: [1],
     *     &quot;dbIds&quot;: [2],
     *     &quot;tableIds&quot;: {
     *         &quot;3&quot;: [
     *             &quot;table&quot;
     *         ]
     *     }
     * }</p>
     */
    @NameInMap("Param")
    public String param;

    public static CreateInventoryJobRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateInventoryJobRequest self = new CreateInventoryJobRequest();
        return TeaModel.build(map, self);
    }

    public CreateInventoryJobRequest setParam(String param) {
        this.param = param;
        return this;
    }
    public String getParam() {
        return this.param;
    }

}
