class array:
    def __init__(self, typecode, initial_list=None):
        self.typecode = typecode
        self.data = list(initial_list) if initial_list is not None else []