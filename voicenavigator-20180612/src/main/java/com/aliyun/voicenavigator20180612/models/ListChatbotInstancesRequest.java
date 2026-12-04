// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.voicenavigator20180612.models;

import com.aliyun.tea.*;

public class ListChatbotInstancesRequest extends TeaModel {
    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>af81a389-91f0-4157-8d82-720edd02b66a</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The parameters of the Natural Language Understanding (NLU) service, represented as a JSON object string. The specific content varies based on the service type used.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;agentId&quot;:&quot;1609032&quot;,&quot;agentLlm&quot;:&quot;true&quot;,&quot;isCCCAgent&quot;:&quot;false&quot;,&quot;agentKey&quot;:&quot;930def31e0d7dd2f7e9bc0927781c93d&quot;}</p>
     */
    @NameInMap("NluServiceParamsJson")
    public String nluServiceParamsJson;

    /**
     * <p>The type of the Natural Language Understanding (NLU) service.</p>
     * 
     * <strong>example:</strong>
     * <p>CCC_AUTHORIZED</p>
     */
    @NameInMap("NluServiceType")
    public String nluServiceType;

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
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The integration source of the associated instance. Set this parameter to CCC when integrating with Cloud Call Center.</p>
     * 
     * <strong>example:</strong>
     * <p>CCC</p>
     */
    @NameInMap("UnionSource")
    public String unionSource;

    public static ListChatbotInstancesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListChatbotInstancesRequest self = new ListChatbotInstancesRequest();
        return TeaModel.build(map, self);
    }

    public ListChatbotInstancesRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListChatbotInstancesRequest setNluServiceParamsJson(String nluServiceParamsJson) {
        this.nluServiceParamsJson = nluServiceParamsJson;
        return this;
    }
    public String getNluServiceParamsJson() {
        return this.nluServiceParamsJson;
    }

    public ListChatbotInstancesRequest setNluServiceType(String nluServiceType) {
        this.nluServiceType = nluServiceType;
        return this;
    }
    public String getNluServiceType() {
        return this.nluServiceType;
    }

    public ListChatbotInstancesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListChatbotInstancesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListChatbotInstancesRequest setUnionSource(String unionSource) {
        this.unionSource = unionSource;
        return this;
    }
    public String getUnionSource() {
        return this.unionSource;
    }

}
