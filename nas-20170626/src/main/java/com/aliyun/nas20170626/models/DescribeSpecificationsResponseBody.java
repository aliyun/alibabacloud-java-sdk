// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.nas20170626.models;

import com.aliyun.tea.*;

public class DescribeSpecificationsResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>BC7C825C-5F65-4B56-BEF6-98C56C7C****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The collection of available specification configurations.</p>
     */
    @NameInMap("Specifications")
    public DescribeSpecificationsResponseBodySpecifications specifications;

    public static DescribeSpecificationsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSpecificationsResponseBody self = new DescribeSpecificationsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSpecificationsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSpecificationsResponseBody setSpecifications(DescribeSpecificationsResponseBodySpecifications specifications) {
        this.specifications = specifications;
        return this;
    }
    public DescribeSpecificationsResponseBodySpecifications getSpecifications() {
        return this.specifications;
    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleConditionCondition extends TeaModel {
        @NameInMap("ConditionName")
        public String conditionName;

        @NameInMap("ConditionOption")
        public String conditionOption;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleConditionCondition build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleConditionCondition self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleConditionCondition();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleConditionCondition setConditionName(String conditionName) {
            this.conditionName = conditionName;
            return this;
        }
        public String getConditionName() {
            return this.conditionName;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleConditionCondition setConditionOption(String conditionOption) {
            this.conditionOption = conditionOption;
            return this;
        }
        public String getConditionOption() {
            return this.conditionOption;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleCondition extends TeaModel {
        @NameInMap("Condition")
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleConditionCondition> condition;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleCondition build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleCondition self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleCondition();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleCondition setCondition(java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleConditionCondition> condition) {
            this.condition = condition;
            return this;
        }
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleConditionCondition> getCondition() {
            return this.condition;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisible extends TeaModel {
        @NameInMap("Condition")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleCondition condition;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisible build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisible self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisible();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisible setCondition(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleCondition condition) {
            this.condition = condition;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisibleCondition getCondition() {
            return this.condition;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisible extends TeaModel {
        @NameInMap("Invisible")
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisible> invisible;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisible build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisible self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisible();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisible setInvisible(java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisible> invisible) {
            this.invisible = invisible;
            return this;
        }
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisibleInvisible> getInvisible() {
            return this.invisible;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKeyOption extends TeaModel {
        @NameInMap("Option")
        public java.util.List<String> option;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKeyOption build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKeyOption self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKeyOption();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKeyOption setOption(java.util.List<String> option) {
            this.option = option;
            return this;
        }
        public java.util.List<String> getOption() {
            return this.option;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKey extends TeaModel {
        @NameInMap("Name")
        public String name;

        @NameInMap("Option")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKeyOption option;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKey build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKey self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKey();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKey setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKey setOption(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKeyOption option) {
            this.option = option;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKeyOption getOption() {
            return this.option;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideConditionCondition extends TeaModel {
        @NameInMap("ConditionName")
        public String conditionName;

        @NameInMap("ConditionOption")
        public String conditionOption;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideConditionCondition build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideConditionCondition self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideConditionCondition();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideConditionCondition setConditionName(String conditionName) {
            this.conditionName = conditionName;
            return this;
        }
        public String getConditionName() {
            return this.conditionName;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideConditionCondition setConditionOption(String conditionOption) {
            this.conditionOption = conditionOption;
            return this;
        }
        public String getConditionOption() {
            return this.conditionOption;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideCondition extends TeaModel {
        @NameInMap("Condition")
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideConditionCondition> condition;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideCondition build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideCondition self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideCondition();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideCondition setCondition(java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideConditionCondition> condition) {
            this.condition = condition;
            return this;
        }
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideConditionCondition> getCondition() {
            return this.condition;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideOption extends TeaModel {
        @NameInMap("Option")
        public java.util.List<String> option;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideOption build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideOption self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideOption();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideOption setOption(java.util.List<String> option) {
            this.option = option;
            return this;
        }
        public java.util.List<String> getOption() {
            return this.option;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverride extends TeaModel {
        @NameInMap("Condition")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideCondition condition;

        @NameInMap("Option")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideOption option;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverride build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverride self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverride();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverride setCondition(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideCondition condition) {
            this.condition = condition;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideCondition getCondition() {
            return this.condition;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverride setOption(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideOption option) {
            this.option = option;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverrideOption getOption() {
            return this.option;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverride extends TeaModel {
        @NameInMap("Override")
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverride> override;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverride build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverride self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverride();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverride setOverride(java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverride> override) {
            this.override = override;
            return this;
        }
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverrideOverride> getOverride() {
            return this.override;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShipValue extends TeaModel {
        @NameInMap("Value")
        public java.util.List<String> value;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShipValue build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShipValue self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShipValue();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShipValue setValue(java.util.List<String> value) {
            this.value = value;
            return this;
        }
        public java.util.List<String> getValue() {
            return this.value;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShip extends TeaModel {
        @NameInMap("Key")
        public String key;

        @NameInMap("Value")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShipValue value;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShip build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShip self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShip();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShip setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShip setValue(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShipValue value) {
            this.value = value;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShipValue getValue() {
            return this.value;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShip extends TeaModel {
        @NameInMap("RelationShip")
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShip> relationShip;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShip build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShip self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShip();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShip setRelationShip(java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShip> relationShip) {
            this.relationShip = relationShip;
            return this;
        }
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShipRelationShip> getRelationShip() {
            return this.relationShip;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelation extends TeaModel {
        @NameInMap("RelationName")
        public String relationName;

        @NameInMap("RelationShip")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShip relationShip;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelation build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelation self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelation();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelation setRelationName(String relationName) {
            this.relationName = relationName;
            return this;
        }
        public String getRelationName() {
            return this.relationName;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelation setRelationShip(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShip relationShip) {
            this.relationShip = relationShip;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelationRelationShip getRelationShip() {
            return this.relationShip;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelation extends TeaModel {
        @NameInMap("Relation")
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelation> relation;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelation build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelation self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelation();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelation setRelation(java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelation> relation) {
            this.relation = relation;
            return this;
        }
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelationRelation> getRelation() {
            return this.relation;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameterParameter extends TeaModel {
        @NameInMap("ParameterName")
        public String parameterName;

        @NameInMap("Value")
        public Long value;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameterParameter build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameterParameter self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameterParameter();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameterParameter setParameterName(String parameterName) {
            this.parameterName = parameterName;
            return this;
        }
        public String getParameterName() {
            return this.parameterName;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameterParameter setValue(Long value) {
            this.value = value;
            return this;
        }
        public Long getValue() {
            return this.value;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameter extends TeaModel {
        @NameInMap("Parameter")
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameterParameter> parameter;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameter build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameter self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameter();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameter setParameter(java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameterParameter> parameter) {
            this.parameter = parameter;
            return this;
        }
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameterParameter> getParameter() {
            return this.parameter;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinition extends TeaModel {
        @NameInMap("OptionName")
        public String optionName;

        @NameInMap("Parameter")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameter parameter;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinition build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinition self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinition();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinition setOptionName(String optionName) {
            this.optionName = optionName;
            return this;
        }
        public String getOptionName() {
            return this.optionName;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinition setParameter(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameter parameter) {
            this.parameter = parameter;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinitionParameter getParameter() {
            return this.parameter;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinition extends TeaModel {
        @NameInMap("Definition")
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinition> definition;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinition build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinition self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinition();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinition setDefinition(java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinition> definition) {
            this.definition = definition;
            return this;
        }
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinitionDefinition> getDefinition() {
            return this.definition;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueOption extends TeaModel {
        @NameInMap("Option")
        public java.util.List<String> option;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueOption build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueOption self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueOption();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueOption setOption(java.util.List<String> option) {
            this.option = option;
            return this;
        }
        public java.util.List<String> getOption() {
            return this.option;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValue extends TeaModel {
        @NameInMap("Definition")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinition definition;

        @NameInMap("Name")
        public String name;

        @NameInMap("Option")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueOption option;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValue build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValue self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValue();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValue setDefinition(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinition definition) {
            this.definition = definition;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueDefinition getDefinition() {
            return this.definition;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValue setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValue setOption(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueOption option) {
            this.option = option;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValueOption getOption() {
            return this.option;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecificationSpecification extends TeaModel {
        @NameInMap("Invisible")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisible invisible;

        @NameInMap("Key")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKey key;

        @NameInMap("Name")
        public String name;

        @NameInMap("Override")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverride override;

        @NameInMap("Relation")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelation relation;

        @NameInMap("Value")
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValue value;

        public static DescribeSpecificationsResponseBodySpecificationsSpecificationSpecification build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecificationSpecification self = new DescribeSpecificationsResponseBodySpecificationsSpecificationSpecification();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecification setInvisible(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisible invisible) {
            this.invisible = invisible;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationInvisible getInvisible() {
            return this.invisible;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecification setKey(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKey key) {
            this.key = key;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationKey getKey() {
            return this.key;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecification setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecification setOverride(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverride override) {
            this.override = override;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationOverride getOverride() {
            return this.override;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecification setRelation(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelation relation) {
            this.relation = relation;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationRelation getRelation() {
            return this.relation;
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecification setValue(DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValue value) {
            this.value = value;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecificationSpecificationValue getValue() {
            return this.value;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecificationsSpecification extends TeaModel {
        @NameInMap("Specification")
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecification> specification;

        public static DescribeSpecificationsResponseBodySpecificationsSpecification build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecificationsSpecification self = new DescribeSpecificationsResponseBodySpecificationsSpecification();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecificationsSpecification setSpecification(java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecification> specification) {
            this.specification = specification;
            return this;
        }
        public java.util.List<DescribeSpecificationsResponseBodySpecificationsSpecificationSpecification> getSpecification() {
            return this.specification;
        }

    }

    public static class DescribeSpecificationsResponseBodySpecifications extends TeaModel {
        @NameInMap("Specification")
        public DescribeSpecificationsResponseBodySpecificationsSpecification specification;

        public static DescribeSpecificationsResponseBodySpecifications build(java.util.Map<String, ?> map) throws Exception {
            DescribeSpecificationsResponseBodySpecifications self = new DescribeSpecificationsResponseBodySpecifications();
            return TeaModel.build(map, self);
        }

        public DescribeSpecificationsResponseBodySpecifications setSpecification(DescribeSpecificationsResponseBodySpecificationsSpecification specification) {
            this.specification = specification;
            return this;
        }
        public DescribeSpecificationsResponseBodySpecificationsSpecification getSpecification() {
            return this.specification;
        }

    }

}
