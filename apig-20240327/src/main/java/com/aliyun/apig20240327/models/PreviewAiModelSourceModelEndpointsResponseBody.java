// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class PreviewAiModelSourceModelEndpointsResponseBody extends TeaModel {
    /**
     * <p>The result code for the request.</p>
     * 
     * <strong>example:</strong>
     * <p>Ok</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The preview results. Previewing does not modify model cards or publish APIs.</p>
     */
    @NameInMap("data")
    public PreviewAiModelSourceModelEndpointsResponseBodyData data;

    /**
     * <p>The description of the request processing result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>01234567-89AB-4CDE-8F01-23456789ABCD</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static PreviewAiModelSourceModelEndpointsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        PreviewAiModelSourceModelEndpointsResponseBody self = new PreviewAiModelSourceModelEndpointsResponseBody();
        return TeaModel.build(map, self);
    }

    public PreviewAiModelSourceModelEndpointsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public PreviewAiModelSourceModelEndpointsResponseBody setData(PreviewAiModelSourceModelEndpointsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public PreviewAiModelSourceModelEndpointsResponseBodyData getData() {
        return this.data;
    }

    public PreviewAiModelSourceModelEndpointsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public PreviewAiModelSourceModelEndpointsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAdded extends TeaModel {
        /**
         * <p>The conversion target path. Populated with /v1/chat/completions only during new Messages conversion.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/chat/completions</p>
         */
        @NameInMap("convertTo")
        public String convertTo;

        /**
         * <p>The request path added relative to the current declaration of the model card.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/messages</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The client-facing protocol type of the added endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>AnthropicCompatible</p>
         */
        @NameInMap("type")
        public String type;

        public static PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAdded build(java.util.Map<String, ?> map) throws Exception {
            PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAdded self = new PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAdded();
            return TeaModel.build(map, self);
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAdded setConvertTo(String convertTo) {
            this.convertTo = convertTo;
            return this;
        }
        public String getConvertTo() {
            return this.convertTo;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAdded setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAdded setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAvailablePaths extends TeaModel {
        /**
         * <p>The conversion target path. Populated with /v1/chat/completions only during new Messages conversion.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/chat/completions</p>
         */
        @NameInMap("convertTo")
        public String convertTo;

        /**
         * <p>The request path supported by the current model and connection.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/messages</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The protocol type used by the client when calling this endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>AnthropicCompatible</p>
         */
        @NameInMap("type")
        public String type;

        public static PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAvailablePaths build(java.util.Map<String, ?> map) throws Exception {
            PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAvailablePaths self = new PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAvailablePaths();
            return TeaModel.build(map, self);
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAvailablePaths setConvertTo(String convertTo) {
            this.convertTo = convertTo;
            return this;
        }
        public String getConvertTo() {
            return this.convertTo;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAvailablePaths setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAvailablePaths setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences extends TeaModel {
        /**
         * <p>The ID of the API that references this model card.</p>
         * 
         * <strong>example:</strong>
         * <p>api-d00000000000000000000</p>
         */
        @NameInMap("apiId")
        public String apiId;

        /**
         * <p>The ID of the logical model that references this model card.</p>
         * 
         * <strong>example:</strong>
         * <p>vm-d00000000000000000000</p>
         */
        @NameInMap("logicalModelId")
        public String logicalModelId;

        /**
         * <p>The ID of the referenced model card from the model source.</p>
         * 
         * <strong>example:</strong>
         * <p>msc-d00000000000000000000</p>
         */
        @NameInMap("modelCardId")
        public String modelCardId;

        /**
         * <p>The ID of the referenced object. When objectType is LogicalModel, the value is the logical model ID.</p>
         * 
         * <strong>example:</strong>
         * <p>vm-d00000000000000000000</p>
         */
        @NameInMap("objectId")
        public String objectId;

        /**
         * <p>The object type used to locate new LogicalModel references. Omitted for legacy API references.</p>
         * 
         * <strong>example:</strong>
         * <p>LogicalModel</p>
         */
        @NameInMap("objectType")
        public String objectType;

        /**
         * <p>The role of the model card in the reference. SelectedModel indicates a directly selected model, Target indicates the target of a logical model, Fallback indicates a fallback model, and Service indicates a service reference.</p>
         * 
         * <strong>example:</strong>
         * <p>Target</p>
         */
        @NameInMap("role")
        public String role;

        /**
         * <p>The ID of the publish route entry for the published routing that references this model card.</p>
         * 
         * <strong>example:</strong>
         * <p>route-d00000000000000000000</p>
         */
        @NameInMap("routeId")
        public String routeId;

        /**
         * <p>The ID of the corresponding service when the model is referenced through a service.</p>
         * 
         * <strong>example:</strong>
         * <p>svc-d00000000000000000000</p>
         */
        @NameInMap("serviceId")
        public String serviceId;

        /**
         * <p>The configuration state of the reference. Draft indicates a draft state, and Published indicates a published state.</p>
         * 
         * <strong>example:</strong>
         * <p>Published</p>
         */
        @NameInMap("state")
        public String state;

        public static PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences build(java.util.Map<String, ?> map) throws Exception {
            PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences self = new PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences();
            return TeaModel.build(map, self);
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences setApiId(String apiId) {
            this.apiId = apiId;
            return this;
        }
        public String getApiId() {
            return this.apiId;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences setLogicalModelId(String logicalModelId) {
            this.logicalModelId = logicalModelId;
            return this;
        }
        public String getLogicalModelId() {
            return this.logicalModelId;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences setModelCardId(String modelCardId) {
            this.modelCardId = modelCardId;
            return this;
        }
        public String getModelCardId() {
            return this.modelCardId;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences setRouteId(String routeId) {
            this.routeId = routeId;
            return this;
        }
        public String getRouteId() {
            return this.routeId;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences setServiceId(String serviceId) {
            this.serviceId = serviceId;
            return this;
        }
        public String getServiceId() {
            return this.serviceId;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

    }

    public static class PreviewAiModelSourceModelEndpointsResponseBodyDataItemsRemoved extends TeaModel {
        /**
         * <p>The conversion target path. Populated with /v1/chat/completions only during new Messages conversion.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/chat/completions</p>
         */
        @NameInMap("convertTo")
        public String convertTo;

        /**
         * <p>The request path declared in the model card that is no longer available.</p>
         * 
         * <strong>example:</strong>
         * <p>/v1/messages</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The client protocol type originally used by the endpoint that is no longer available.</p>
         * 
         * <strong>example:</strong>
         * <p>AnthropicCompatible</p>
         */
        @NameInMap("type")
        public String type;

        public static PreviewAiModelSourceModelEndpointsResponseBodyDataItemsRemoved build(java.util.Map<String, ?> map) throws Exception {
            PreviewAiModelSourceModelEndpointsResponseBodyDataItemsRemoved self = new PreviewAiModelSourceModelEndpointsResponseBodyDataItemsRemoved();
            return TeaModel.build(map, self);
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsRemoved setConvertTo(String convertTo) {
            this.convertTo = convertTo;
            return this;
        }
        public String getConvertTo() {
            return this.convertTo;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsRemoved setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItemsRemoved setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class PreviewAiModelSourceModelEndpointsResponseBodyDataItems extends TeaModel {
        /**
         * <p>The candidate endpoints added compared to the current model card.</p>
         */
        @NameInMap("added")
        public java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAdded> added;

        /**
         * <p>The candidate endpoints available for the current model and connection. Only converted endpoints include convertTo.</p>
         */
        @NameInMap("availablePaths")
        public java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAvailablePaths> availablePaths;

        /**
         * <p>The basis for capability confirmation after binding the model source. Pass expectedEndpointBasis as is when saving the new declaration. Re-preview if it expires.</p>
         * 
         * <strong>example:</strong>
         * <p>c3a9ef417bd28e6081f502db7a3649eaf2b804cd93a16f7e48d5b03cb7926ef1</p>
         */
        @NameInMap("endpointBasis")
        public String endpointBasis;

        /**
         * <p>The endpoint declaration version generated during preview. Version 2 distinguishes between native and converted calls.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("endpointSchemaVersion")
        public Integer endpointSchemaVersion;

        /**
         * <p>The invocation mode for Messages. native indicates native mode, and convert indicates conversion mode. Omitted when unavailable.</p>
         * 
         * <strong>example:</strong>
         * <p>convert</p>
         */
        @NameInMap("messagesMode")
        public String messagesMode;

        /**
         * <p>Indicates whether a declaration version upgrade or invocation mode change occurred when both the old and new declarations include Messages.</p>
         */
        @NameInMap("messagesModeChanged")
        public Boolean messagesModeChanged;

        /**
         * <p>The reason why Messages is unavailable or connection information is pending confirmation.</p>
         * 
         * <strong>example:</strong>
         * <p>messages_binding_unconfirmed</p>
         */
        @NameInMap("messagesReason")
        public String messagesReason;

        /**
         * <p>The ID of the existing model card. Omitted when previewing by model name.</p>
         * 
         * <strong>example:</strong>
         * <p>msc-d00000000000000000000</p>
         */
        @NameInMap("modelCardId")
        public String modelCardId;

        /**
         * <p>The name of the model.</p>
         * 
         * <strong>example:</strong>
         * <p>doubao-seed-2-1-lite-260915</p>
         */
        @NameInMap("modelName")
        public String modelName;

        /**
         * <p>The API routes that reference this model card and their statuses, used to confirm the impact of changes.</p>
         */
        @NameInMap("references")
        public java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences> references;

        /**
         * <p>The endpoints declared in the current model card that are no longer available.</p>
         */
        @NameInMap("removed")
        public java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItemsRemoved> removed;

        /**
         * <p>The version number of the existing model card during preview. Used for concurrency validation during updates.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("version")
        public Long version;

        public static PreviewAiModelSourceModelEndpointsResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            PreviewAiModelSourceModelEndpointsResponseBodyDataItems self = new PreviewAiModelSourceModelEndpointsResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItems setAdded(java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAdded> added) {
            this.added = added;
            return this;
        }
        public java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAdded> getAdded() {
            return this.added;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItems setAvailablePaths(java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAvailablePaths> availablePaths) {
            this.availablePaths = availablePaths;
            return this;
        }
        public java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItemsAvailablePaths> getAvailablePaths() {
            return this.availablePaths;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItems setEndpointBasis(String endpointBasis) {
            this.endpointBasis = endpointBasis;
            return this;
        }
        public String getEndpointBasis() {
            return this.endpointBasis;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItems setEndpointSchemaVersion(Integer endpointSchemaVersion) {
            this.endpointSchemaVersion = endpointSchemaVersion;
            return this;
        }
        public Integer getEndpointSchemaVersion() {
            return this.endpointSchemaVersion;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItems setMessagesMode(String messagesMode) {
            this.messagesMode = messagesMode;
            return this;
        }
        public String getMessagesMode() {
            return this.messagesMode;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItems setMessagesModeChanged(Boolean messagesModeChanged) {
            this.messagesModeChanged = messagesModeChanged;
            return this;
        }
        public Boolean getMessagesModeChanged() {
            return this.messagesModeChanged;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItems setMessagesReason(String messagesReason) {
            this.messagesReason = messagesReason;
            return this;
        }
        public String getMessagesReason() {
            return this.messagesReason;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItems setModelCardId(String modelCardId) {
            this.modelCardId = modelCardId;
            return this;
        }
        public String getModelCardId() {
            return this.modelCardId;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItems setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItems setReferences(java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences> references) {
            this.references = references;
            return this;
        }
        public java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItemsReferences> getReferences() {
            return this.references;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItems setRemoved(java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItemsRemoved> removed) {
            this.removed = removed;
            return this;
        }
        public java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItemsRemoved> getRemoved() {
            return this.removed;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyDataItems setVersion(Long version) {
            this.version = version;
            return this;
        }
        public Long getVersion() {
            return this.version;
        }

    }

    public static class PreviewAiModelSourceModelEndpointsResponseBodyData extends TeaModel {
        /**
         * <p>Indicates whether this is a draft preview. Draft results are for display only. Re-preview after binding the model source.</p>
         */
        @NameInMap("draft")
        public Boolean draft;

        /**
         * <p>The model endpoint preview results returned in the order of the request.</p>
         */
        @NameInMap("items")
        public java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItems> items;

        public static PreviewAiModelSourceModelEndpointsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            PreviewAiModelSourceModelEndpointsResponseBodyData self = new PreviewAiModelSourceModelEndpointsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyData setDraft(Boolean draft) {
            this.draft = draft;
            return this;
        }
        public Boolean getDraft() {
            return this.draft;
        }

        public PreviewAiModelSourceModelEndpointsResponseBodyData setItems(java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<PreviewAiModelSourceModelEndpointsResponseBodyDataItems> getItems() {
            return this.items;
        }

    }

}
