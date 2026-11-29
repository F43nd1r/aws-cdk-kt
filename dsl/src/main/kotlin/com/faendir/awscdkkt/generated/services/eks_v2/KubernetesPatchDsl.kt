package com.faendir.awscdkkt.generated.services.eks_v2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.eks_v2.KubernetesPatch
import software.amazon.awscdk.services.eks_v2.KubernetesPatchProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.kubernetesPatch(
  id: String,
  props: KubernetesPatchProps,
  initializer: @AwsCdkDsl KubernetesPatch.() -> Unit = {},
): KubernetesPatch = KubernetesPatch(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildKubernetesPatch(id: String, initializer: @AwsCdkDsl KubernetesPatch.Builder.() -> Unit = {}): KubernetesPatch = KubernetesPatch.Builder.create(this, id).apply(initializer).build()
