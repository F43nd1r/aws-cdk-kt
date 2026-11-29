package com.faendir.awscdkkt.generated.services.lookoutvision

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.lookoutvision.CfnProject
import software.amazon.awscdk.services.lookoutvision.CfnProjectProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnProject(
  id: String,
  props: CfnProjectProps,
  initializer: @AwsCdkDsl CfnProject.() -> Unit = {},
): CfnProject = CfnProject(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnProject(id: String, initializer: @AwsCdkDsl CfnProject.Builder.() -> Unit = {}): CfnProject = CfnProject.Builder.create(this, id).apply(initializer).build()
