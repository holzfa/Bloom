package entityTree

abstract class UniqueGenerator {
    protected var currentId: Int = 0

    protected fun newId(): Int = currentId++
}