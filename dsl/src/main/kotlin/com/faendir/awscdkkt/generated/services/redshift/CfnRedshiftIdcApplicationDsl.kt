package com.faendir.awscdkkt.generated.services.redshift

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.redshift.CfnRedshiftIdcApplication
import software.amazon.awscdk.services.redshift.CfnRedshiftIdcApplicationProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnRedshiftIdcApplication(
  id: String,
  props: CfnRedshiftIdcApplicationProps,
  initializer: @AwsCdkDsl CfnRedshiftIdcApplication.() -> Unit = {},
): CfnRedshiftIdcApplication = CfnRedshiftIdcApplication(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnRedshiftIdcApplication(id: String, initializer: @AwsCdkDsl CfnRedshiftIdcApplication.Builder.() -> Unit = {}): CfnRedshiftIdcApplication = CfnRedshiftIdcApplication.Builder.create(this, id).apply(initializer).build()
