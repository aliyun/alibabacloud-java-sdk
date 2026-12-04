// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.voicenavigator20180612.models;

import com.aliyun.tea.*;

public class ListInstancesRequest extends TeaModel {
    /**
     * <p>The list of digital employee scenario IDs.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;e4bebxxxxxxxxxxx&quot;]</p>
     */
    @NameInMap("InstanceIdListJsonString")
    public String instanceIdListJsonString;

    /**
     * <p>The filter condition for the scenario name.</p>
     * 
     * <strong>example:</strong>
     * <p>Test</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The NLU type and the filter condition for the source of dialog capabilities. If you do not specify this parameter, all sources are selected. Valid values:</p>
     * <ul>
     * <li><p>MANAGED: Managed. <strong>[Deprecated]</strong></p>
     * </li>
     * <li><p>AUTHORIZED: Authorized. Public cloud: Intelligent Robot service.</p>
     * </li>
     * <li><p>PROVIDED: Private. Configured by specifying the AccessKey ID, AccessKey secret, and chatEndpoint in the O&amp;M console.</p>
     * </li>
     * <li><p>CCC_AUTHORIZED: Chatbot authorized by Cloud Call Center.</p>
     * </li>
     * <li><p>CCC_FUNCTION: Alibaba Cloud Function Compute.</p>
     * </li>
     * <li><p>SSE_FUNCTION: Streaming function service. Function Compute that supports Server-Sent Events (SSE), used to integrate with third-party large language model chatbots.</p>
     * </li>
     * <li><p>PROMPTS: Integrated with foundation models such as Qwen.</p>
     * </li>
     * <li><p>LOCAL: Apsara Stack. Local Chatbot.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[&quot;CCC_AUTHORIZED&quot;]</p>
     */
    @NameInMap("NluServiceTypeListJsonString")
    public String nluServiceTypeListJsonString;

    /**
     * <p>The filter condition for the inbound number.</p>
     * 
     * <strong>example:</strong>
     * <p>021xxxxxxx</p>
     */
    @NameInMap("Number")
    public String number;

    /**
     * <p>The page number.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The filter condition for the current scenario status. If you do not specify this parameter, all statuses are selected by default. Valid values:</p>
     * <ul>
     * <li>DISABLED: Offline.</li>
     * <li>PUBLISHED: Published.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PUBLISHED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The instance ID. If UnionSource is set to CCC, set UnionInstanceId to the ID of the Cloud Call Center instance.</p>
     * 
     * <strong>example:</strong>
     * <p>zhyl</p>
     */
    @NameInMap("UnionInstanceId")
    public String unionInstanceId;

    /**
     * <p>The source. Valid values:</p>
     * <ul>
     * <li>CCC: Cloud Call Center.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CCC</p>
     */
    @NameInMap("UnionSource")
    public String unionSource;

    public static ListInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListInstancesRequest self = new ListInstancesRequest();
        return TeaModel.build(map, self);
    }

    public ListInstancesRequest setInstanceIdListJsonString(String instanceIdListJsonString) {
        this.instanceIdListJsonString = instanceIdListJsonString;
        return this;
    }
    public String getInstanceIdListJsonString() {
        return this.instanceIdListJsonString;
    }

    public ListInstancesRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListInstancesRequest setNluServiceTypeListJsonString(String nluServiceTypeListJsonString) {
        this.nluServiceTypeListJsonString = nluServiceTypeListJsonString;
        return this;
    }
    public String getNluServiceTypeListJsonString() {
        return this.nluServiceTypeListJsonString;
    }

    public ListInstancesRequest setNumber(String number) {
        this.number = number;
        return this;
    }
    public String getNumber() {
        return this.number;
    }

    public ListInstancesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListInstancesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListInstancesRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListInstancesRequest setUnionInstanceId(String unionInstanceId) {
        this.unionInstanceId = unionInstanceId;
        return this;
    }
    public String getUnionInstanceId() {
        return this.unionInstanceId;
    }

    public ListInstancesRequest setUnionSource(String unionSource) {
        this.unionSource = unionSource;
        return this;
    }
    public String getUnionSource() {
        return this.unionSource;
    }

}
