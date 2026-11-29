package com.faendir.awscdkkt.generated.services.cur

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.cur.CfnReportDefinition
import software.amazon.awscdk.services.cur.CfnReportDefinitionProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnReportDefinition(
  id: String,
  props: CfnReportDefinitionProps,
  initializer: @AwsCdkDsl CfnReportDefinition.() -> Unit = {},
): CfnReportDefinition = CfnReportDefinition(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnReportDefinition(id: String, initializer: @AwsCdkDsl CfnReportDefinition.Builder.() -> Unit = {}): CfnReportDefinition = CfnReportDefinition.Builder.create(this, id).apply(initializer).build()
