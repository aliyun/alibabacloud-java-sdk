// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class ListModelProvidersForRoutingResponseBody extends TeaModel {
    /**
     * <p>The candidate results of the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;ProviderList&quot;:[{&quot;ProviderName&quot;:&quot;seedance&quot;,&quot;Name&quot;:&quot;Seedance&quot;,&quot;ProviderType&quot;:&quot;Managed&quot;}]}</p>
     */
    @NameInMap("Data")
    public ListModelProvidersForRoutingResponseBodyData data;

    /**
     * <p>The request ID, which uniquely identifies the request.</p>
     * 
     * <strong>example:</strong>
     * <p>XXXXXXXX-XXXX-XXXX-XXXX-XXXXXXXXXXXX</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListModelProvidersForRoutingResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListModelProvidersForRoutingResponseBody self = new ListModelProvidersForRoutingResponseBody();
        return TeaModel.build(map, self);
    }

    public ListModelProvidersForRoutingResponseBody setData(ListModelProvidersForRoutingResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListModelProvidersForRoutingResponseBodyData getData() {
        return this.data;
    }

    public ListModelProvidersForRoutingResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListModelProvidersForRoutingResponseBodyDataProviderList extends TeaModel {
        /**
         * <p>The display name of the provider.</p>
         * 
         * <strong>example:</strong>
         * <p>Seedance</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The provider code used to query candidate models.</p>
         * 
         * <strong>example:</strong>
         * <p>seedance</p>
         */
        @NameInMap("ProviderName")
        public String providerName;

        /**
         * <p>The type of the provider.</p>
         * 
         * <strong>example:</strong>
         * <p>Managed</p>
         */
        @NameInMap("ProviderType")
        public String providerType;

        public static ListModelProvidersForRoutingResponseBodyDataProviderList build(java.util.Map<String, ?> map) throws Exception {
            ListModelProvidersForRoutingResponseBodyDataProviderList self = new ListModelProvidersForRoutingResponseBodyDataProviderList();
            return TeaModel.build(map, self);
        }

        public ListModelProvidersForRoutingResponseBodyDataProviderList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListModelProvidersForRoutingResponseBodyDataProviderList setProviderName(String providerName) {
            this.providerName = providerName;
            return this;
        }
        public String getProviderName() {
            return this.providerName;
        }

        public ListModelProvidersForRoutingResponseBodyDataProviderList setProviderType(String providerType) {
            this.providerType = providerType;
            return this;
        }
        public String getProviderType() {
            return this.providerType;
        }

    }

    public static class ListModelProvidersForRoutingResponseBodyData extends TeaModel {
        /**
         * <p>The additional third-party providers available for the current scenario.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;ProviderName&quot;:&quot;seedance&quot;,&quot;Name&quot;:&quot;Seedance&quot;,&quot;ProviderType&quot;:&quot;Managed&quot;}]</p>
         */
        @NameInMap("ProviderList")
        public java.util.List<ListModelProvidersForRoutingResponseBodyDataProviderList> providerList;

        public static ListModelProvidersForRoutingResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListModelProvidersForRoutingResponseBodyData self = new ListModelProvidersForRoutingResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListModelProvidersForRoutingResponseBodyData setProviderList(java.util.List<ListModelProvidersForRoutingResponseBodyDataProviderList> providerList) {
            this.providerList = providerList;
            return this;
        }
        public java.util.List<ListModelProvidersForRoutingResponseBodyDataProviderList> getProviderList() {
            return this.providerList;
        }

    }

}
