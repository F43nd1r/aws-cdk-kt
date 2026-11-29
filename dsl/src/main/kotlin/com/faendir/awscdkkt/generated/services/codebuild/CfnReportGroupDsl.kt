package com.faendir.awscdkkt.generated.services.codebuild

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.codebuild.CfnReportGroup
import software.amazon.awscdk.services.codebuild.CfnReportGroupProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnReportGroup(
  id: String,
  props: CfnReportGroupProps,
  initializer: @AwsCdkDsl CfnReportGroup.() -> Unit = {},
): CfnReportGroup = CfnReportGroup(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnReportGroup(id: String, initializer: @AwsCdkDsl CfnReportGroup.Builder.() -> Unit = {}): CfnReportGroup = CfnReportGroup.Builder.create(this, id).apply(initializer).build()
