package com.faendir.awscdkkt.generated.services.licensemanager

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.licensemanager.CfnReportGenerator
import software.amazon.awscdk.services.licensemanager.CfnReportGeneratorProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnReportGenerator(
  id: String,
  props: CfnReportGeneratorProps,
  initializer: @AwsCdkDsl CfnReportGenerator.() -> Unit = {},
): CfnReportGenerator = CfnReportGenerator(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnReportGenerator(id: String, initializer: @AwsCdkDsl CfnReportGenerator.Builder.() -> Unit = {}): CfnReportGenerator = CfnReportGenerator.Builder.create(this, id).apply(initializer).build()
